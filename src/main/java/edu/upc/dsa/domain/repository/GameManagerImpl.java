package edu.upc.dsa.domain.repository;

import edu.upc.dsa.domain.dao.*;
import edu.upc.dsa.domain.models.*;
import edu.upc.dsa.security.*;
import edu.upc.dsa.exceptions.BadRequestException;
import edu.upc.dsa.exceptions.ConflictException;
import edu.upc.dsa.exceptions.NotFoundException;
import edu.upc.dsa.exceptions.UnauthorizedException;
import org.apache.log4j.Logger;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameManagerImpl implements GameManager {

    private static GameManager instance;
    private static final Logger logger = Logger.getLogger(GameManagerImpl.class);

    private UserDAO userDAO;
    private CafeteriaItemDAO cafeteriaItemDAO;
    private MinigameDAO minigameDAO;
    private PassedMinigameDAO passedMinigameDAO;
    private BadgeDAO badgeDAO;
    private UserBadgeDAO userBadgeDAO;
    private Map<String, Integer> sessions; // Maps session token -> idUser (int)

    private static final int ECTS_TO_GRADUATE = 240; // A canviar

    private GameManagerImpl() {
        this.userDAO = new UserDAOImpl();
        this.cafeteriaItemDAO = new CafeteriaItemDAOImpl();
        this.minigameDAO = new MinigameDAOImpl();
        this.passedMinigameDAO = new PassedMinigameDAOImpl();
        this.badgeDAO = new BadgeDAOImpl();
        this.userBadgeDAO = new UserBadgeDAOImpl();
        this.sessions = new HashMap<>();
        this.initCafeteriaItems(); // per carregar menú cafe
        this.initMinigames(); // per carregar catàleg minijocs a MariaDB
        this.initBadges(); // per carregar catàleg d'insígnies a MariaDB
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManagerImpl();
        }
        return instance;
    }

    private void initCafeteriaItems() {
        // Només carreguem des de cafeteria.txt si la taula de MariaDB està buida
        if (this.cafeteriaItemDAO.count() > 0) {
            logger.info("Cafeteria catalog already exists in MariaDB (" + this.cafeteriaItemDAO.count() + " items).");
            return;
        }

        try (InputStream is = getClass().getClassLoader().getResourceAsStream("cafeteria.txt")) {
            if (is == null) {
                logger.error("cafeteria.txt not found in resources! Loading default fallback item.");
                this.cafeteriaItemDAO.save(new CafeteriaItem("Cafè amb llet", 10, 15));
                return;
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                boolean isFirstLine = true;

                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) {
                        continue;
                    }
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue;
                    }

                    String[] parts = line.split(";");
                    if (parts.length == 3) {
                        String name = parts[0].trim();
                        int price = Integer.parseInt(parts[1].trim());
                        int energy = Integer.parseInt(parts[2].trim());

                        this.cafeteriaItemDAO.save(new CafeteriaItem(name, price, energy));
                    } else {
                        logger.warn("Skipping malformed line in cafeteria.txt: " + line);
                    }
                }
            }
            logger.info("Cafeteria catalog initialized in MariaDB from cafeteria.txt with " + this.cafeteriaItemDAO.count() + " items.");
        } catch (Exception e) {
            logger.error("Error reading cafeteria.txt", e);
        }
    }

    private void initMinigames() {
        // Només carreguem des de minigames.txt si la taula de MariaDB està buida
        if (this.minigameDAO.count() > 0) {
            logger.info("Minigames catalog already exists in MariaDB (" + this.minigameDAO.count() + " minigames).");
            return;
        }

        try (InputStream is = getClass().getClassLoader().getResourceAsStream("minigames.txt")) {
            if (is == null) {
                logger.error("minigames.txt not found in resources! Loading default fallback minigame.");
                this.minigameDAO.save(new Minigame("Examen de DSA", "Repte inicial", 25, 60, 30));
                return;
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                boolean isFirstLine = true;

                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) {
                        continue;
                    }
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue;
                    }

                    String[] parts = line.split(";");
                    if (parts.length == 5) {
                        String name = parts[0].trim();
                        String description = parts[1].trim();
                        int energyCost = Integer.parseInt(parts[2].trim());
                        int ectsReward = Integer.parseInt(parts[3].trim());
                        int coinsReward = Integer.parseInt(parts[4].trim());

                        this.minigameDAO.save(new Minigame(name, description, energyCost, ectsReward, coinsReward));
                    } else {
                        logger.warn("Skipping malformed line in minigames.txt: " + line);
                    }
                }
            }
            logger.info("Minigames catalog initialized in MariaDB from minigames.txt with " + this.minigameDAO.count() + " minigames.");
        } catch (Exception e) {
            logger.error("Error reading minigames.txt", e);
        }
    }

    private void populatePassedMinigames(User user) {
        if (user == null) return;
        List<PassedMinigame> passedList = this.passedMinigameDAO.findByUserId(user.getIdUser());
        List<String> passedNames = new ArrayList<>();
        for (PassedMinigame pm : passedList) {
            Minigame m = this.minigameDAO.findById(pm.getMinigameId());
            if (m != null) {
                passedNames.add(m.getName());
            }
        }
        user.setPassedMinigames(passedNames);
    }

    // =========================================================================
    // 1. LOOKUP & TRANSLATION METHODS
    // =========================================================================

    @Override
    public int getUserIdByUsername(String username) throws NotFoundException {
        if (username == null || username.trim().isEmpty()) {
            throw new NotFoundException("Username cannot be empty.");
        }
        User user = this.userDAO.findByUsername(username);
        if (user == null) {
            throw new NotFoundException("User '" + username + "' not found.");
        }
        return user.getIdUser();
    }

    @Override
    public int getCafeteriaItemIdByName(String productName) throws NotFoundException {
        if (productName == null || productName.trim().isEmpty()) {
            throw new NotFoundException("Product name cannot be empty.");
        }
        CafeteriaItem item = this.cafeteriaItemDAO.findByName(productName);
        if (item == null) {
            throw new NotFoundException("Cafeteria item '" + productName + "' not found.");
        }
        return item.getIdItem();
    }

    // =========================================================================
    // 2. STUDENT MANAGEMENT & AUTHENTICATION (PERSISTED VIA HIBERNATE ORM)
    // =========================================================================

    @Override
    public User registerUser(Credentials credentials) throws BadRequestException, ConflictException {
        logger.info("Attempting to register user: " + (credentials != null ? credentials.getUsername() : "null"));

        if (credentials == null || credentials.getUsername() == null || credentials.getUsername().trim().isEmpty()
                || credentials.getPassword() == null || credentials.getPassword().trim().isEmpty()
                || credentials.getEmail() == null || credentials.getEmail().trim().isEmpty()) {
            logger.warn("Registration failed: missing required fields.");
            throw new BadRequestException("Username, email, and password are required.");
        }

        if (this.userDAO.findByUsername(credentials.getUsername()) != null) {
            logger.warn("Registration failed: username already exists -> " + credentials.getUsername());
            throw new ConflictException("Username '" + credentials.getUsername() + "' is already taken.");
        }

        if (this.userDAO.findByEmail(credentials.getEmail()) != null) {
            logger.warn("Registration failed: email already exists -> " + credentials.getEmail());
            throw new ConflictException("Email '" + credentials.getEmail() + "' is already registered.");
        }

        String hashedPassword = PasswordHasher.hash(credentials.getPassword());

        User newUser = new User(
                credentials.getUsername().trim(),
                credentials.getEmail().trim(),
                hashedPassword
        );

        this.userDAO.save(newUser);
        logger.info("User registered successfully in MariaDB: " + newUser.getUsername() + " (ID: " + newUser.getIdUser() + ")");
        return newUser.copyWithoutPassword();
    }

    @Override
    public User loginUser(Credentials credentials) throws BadRequestException, NotFoundException, UnauthorizedException {
        logger.info("Attempting login for user: " + (credentials != null ? credentials.getUsername() : "null"));

        if (credentials == null || credentials.getUsername() == null || credentials.getUsername().trim().isEmpty()
                || credentials.getPassword() == null || credentials.getPassword().trim().isEmpty()) {
            logger.warn("Login failed: missing username or password.");
            throw new BadRequestException("Username and password are required.");
        }

        User foundUser = this.userDAO.findByUsername(credentials.getUsername());
        if (foundUser == null) {
            logger.warn("Login failed: user not found -> " + credentials.getUsername());
            throw new NotFoundException("User '" + credentials.getUsername() + "' not found.");
        }

        String storedPassword = foundUser.getPassword();
        String plainPassword = credentials.getPassword();
        boolean authenticated = false;

        if (PasswordHasher.isHashed(storedPassword)) {
            authenticated = PasswordHasher.verify(plainPassword, storedPassword);
        } else if (storedPassword != null && storedPassword.equals(plainPassword)) {
            authenticated = true;

            // Migració mandrosa: passa l'usuari antic a hash al primer login
            foundUser.setPassword(PasswordHasher.hash(plainPassword));
            this.userDAO.update(foundUser);
            logger.info("Migrated legacy password to PBKDF2 hash for user: " + foundUser.getUsername());
        }

        if (!authenticated) {
            logger.warn("Login failed: invalid password for user -> " + credentials.getUsername());
            throw new UnauthorizedException("Invalid password.");
        }

        populatePassedMinigames(foundUser);
        logger.info("User logged in successfully: " + foundUser.getUsername());
        return foundUser;
    }

    @Override
    public User getUserByUsername(String username) throws NotFoundException {
        logger.info("Fetching profile for username: " + username);
        if (username == null || username.trim().isEmpty()) {
            throw new NotFoundException("Username cannot be empty.");
        }
        User user = this.userDAO.findByUsername(username);
        if (user == null) {
            throw new NotFoundException("User '" + username + "' not found.");
        }
        populatePassedMinigames(user);
        return user;
    }

    @Override
    public AuthResponse loginWithToken(Credentials credentials) throws BadRequestException, NotFoundException, UnauthorizedException {
        User foundUser = this.loginUser(credentials);
        String token = java.util.UUID.randomUUID().toString();
        this.sessions.put(token, foundUser.getIdUser());
        logger.info("Token generated for user " + foundUser.getUsername() + ": " + token);
        return new AuthResponse(token, foundUser.copyWithoutPassword());
    }

    @Override
    public User getUserByToken(String authHeader) throws UnauthorizedException {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Missing or invalid Authorization header. Expected: 'Bearer <token>'");
        }
        String token = authHeader.substring(7).trim();
        Integer idUser = this.sessions.get(token);

        if (idUser == null) {
            throw new UnauthorizedException("Invalid or expired session token.");
        }

        User user = this.userDAO.findById(idUser);
        if (user == null) {
            throw new UnauthorizedException("User associated with session token no longer exists.");
        }
        populatePassedMinigames(user);
        return user;
    }

    @Override
    public void deleteUserByToken(String authHeader) throws UnauthorizedException {
        User userToDelete = this.getUserByToken(authHeader);
        int idUser = userToDelete.getIdUser();

        this.passedMinigameDAO.deleteByUserId(idUser);
        this.userDAO.delete(userToDelete);
        this.sessions.values().removeIf(id -> id.equals(idUser));
        logger.info("User deleted from MariaDB via token: " + userToDelete.getUsername());
    }

    // =========================================================================
    // 3. CAMPUS CAFETERIA
    // =========================================================================

    @Override
    public List<CafeteriaItem> getCafeteriaCatalog() {
        List<CafeteriaItem> items = this.cafeteriaItemDAO.findAll();
        logger.info("Fetching cafeteria catalog from MariaDB (" + items.size() + " items).");
        return items;
    }

    @Override
    public User buyCafeteriaItem(CafeteriaOrder order) throws NotFoundException, BadRequestException {
        if (order == null || order.getUserId() <= 0 || order.getProducteId() <= 0) {
            throw new BadRequestException("Order with valid userId and producteId is required.");
        }

        User user = this.userDAO.findById(order.getUserId());
        if (user == null) {
            logger.warn("Purchase failed: user not found -> " + order.getUserId());
            throw new NotFoundException("User with ID '" + order.getUserId() + "' not found.");
        }

        CafeteriaItem item = this.cafeteriaItemDAO.findById(order.getProducteId());
        if (item == null) {
            logger.warn("Purchase failed: cafeteria item not found -> " + order.getProducteId());
            throw new NotFoundException("Cafeteria item '" + order.getProducteId() + "' not found.");
        }

        if (user.getCoins() < item.getPriceCoins()) {
            throw new BadRequestException("Insufficient coins. Required: " + item.getPriceCoins() + ", available: " + user.getCoins());
        }

        user.setCoins(user.getCoins() - item.getPriceCoins());
        int updatedEnergy = Math.min(100, user.getEnergy() + item.getEnergyRecovery());
        user.setEnergy(updatedEnergy);

        // Persistim els nous valors de monedes i energia a MariaDB!
        this.userDAO.update(user);
        this.cafeteriaItemDAO.saveOrder(order);

        populatePassedMinigames(user);
        logger.info("Purchase successful: " + user.getUsername() + " bought " + item.getName()
                + ". Remaining coins: " + user.getCoins() + ", current energy: " + user.getEnergy());
        return user;
    }

    // =========================================================================
    // 4. UTILITY & TESTING METHODS
    // =========================================================================

    @Override
    public int numUsers() {
        return this.userDAO.count();
    }

    @Override
    public int numCafeteriaItems() {
        return this.cafeteriaItemDAO.count();
    }

    @Override
    public void clear() {
        this.passedMinigameDAO.deleteAll();
        this.userDAO.deleteAll();
        this.cafeteriaItemDAO.deleteAll();
        this.minigameDAO.deleteAll();
        this.initCafeteriaItems();
        this.initMinigames();
        this.sessions.clear();
        logger.info("GameManager state cleared (MariaDB tables emptied) and catalogs re-initialized.");
    }

    // =========================================================================
    // 5. CAMPUS MINIGAMES
    // =========================================================================

    private Minigame findMinigameById(int minigameId) {
        return this.minigameDAO.findById(minigameId);
    }

    @Override
    public List<Minigame> getMinigamesCatalog() {
        List<Minigame> catalog = this.minigameDAO.findAll();
        logger.info("Fetching minigames catalog from MariaDB (" + catalog.size() + " minigames).");
        return catalog;
    }

    @Override
    public User startMinigame(String authHeader, int minigameId) throws UnauthorizedException, NotFoundException, BadRequestException {
        User user = this.getUserByToken(authHeader);

        Minigame minigame = findMinigameById(minigameId);
        if (minigame == null) {
            throw new NotFoundException("Minigame with ID '" + minigameId + "' not found.");
        }

        boolean alreadyPassed = this.passedMinigameDAO.hasPassed(user.getIdUser(), minigameId);

        if (!alreadyPassed) {
            if (user.getEnergy() < minigame.getEnergyCost()) {
                throw new BadRequestException("Insufficient energy. Required: " + minigame.getEnergyCost() + ", available: " + user.getEnergy());
            }
            user.setEnergy(user.getEnergy() - minigame.getEnergyCost());
            this.userDAO.update(user);
            logger.info("User " + user.getUsername() + " started new minigame '" + minigame.getName() + "'. Energy left: " + user.getEnergy());
        } else {
            logger.info("User " + user.getUsername() + " replaying passed minigame '" + minigame.getName() + "' (0 energy cost).");
        }

        return user;
    }

    @Override
    public User completeMinigame(String authHeader, int minigameId) throws UnauthorizedException, NotFoundException, BadRequestException {
        User user = this.getUserByToken(authHeader);

        Minigame minigame = findMinigameById(minigameId);
        if (minigame == null) {
            throw new NotFoundException("Minigame with ID '" + minigameId + "' not found.");
        }

        boolean alreadyPassed = this.passedMinigameDAO.hasPassed(user.getIdUser(), minigameId);

        if (!alreadyPassed) {
            this.passedMinigameDAO.save(new PassedMinigame(user.getIdUser(), minigameId));
            user.setEcts(user.getEcts() + minigame.getEctsReward());
            user.setCoins(user.getCoins() + minigame.getCoinsReward());

            if (!user.isGraduated() && user.getEcts() >= ECTS_TO_GRADUATE) {
                user.setGraduated(true);
                user.setGraduationDate(java.time.LocalDateTime.now()
                        .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            }

            logger.info("User " + user.getUsername() + " passed '" + minigame.getName() + "' for the first time! +"
                    + minigame.getEctsReward() + " ECTS, +" + minigame.getCoinsReward() + " coins.");
        } else {
            user.setCoins(user.getCoins() + minigame.getCoinsReward());
            logger.info("User " + user.getUsername() + " re-completed '" + minigame.getName() + "'. +"
                    + minigame.getCoinsReward() + " coins (0 ECTS).");
        }

        this.userDAO.update(user);
        populatePassedMinigames(user);
        return user;
    }
    @Override
    public Minigame getMinigameById(int minigameId) throws NotFoundException {
        Minigame minigame = findMinigameById(minigameId);
        if (minigame == null) {
            throw new NotFoundException("Minigame with ID '" + minigameId + "' not found.");
        }
        return minigame;
    }

    @Override
    public List<PassedMinigame> getPassedMinigames(String authHeader) throws UnauthorizedException {
        User user = this.getUserByToken(authHeader);
        return this.passedMinigameDAO.findByUserId(user.getIdUser());
    }
    // =========================================================================
    // 6. BADGES
    // =========================================================================

    private void initBadges() {
        if (this.badgeDAO.count() > 0) {
            logger.info("Badges catalog already exists in MariaDB (" + this.badgeDAO.count() + " badges).");
            return;
        }

        try (InputStream is = getClass().getClassLoader().getResourceAsStream("badges.txt")) {
            if (is == null) {
                logger.error("badges.txt not found in resources! Loading default fallback badge.");
                Badge fallback = new Badge();
                fallback.setCode("FIRST_MINIGAME");
                fallback.setName("El bachiller");
                fallback.setAvatar("https://cdn-icons-png.flaticon.com/512/3135/3135810.png");
                fallback.setDescription("Has superat el teu primer minijoc.");
                this.badgeDAO.save(fallback);
                return;
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                boolean isFirstLine = true;

                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) {
                        continue;
                    }
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue;
                    }

                    String[] parts = line.split(";");
                    if (parts.length >= 3) {
                        Badge b = new Badge();
                        b.setCode(parts[0].trim());
                        b.setName(parts[1].trim());
                        b.setAvatar(parts[2].trim());
                        b.setDescription(parts.length >= 4 ? parts[3].trim() : "");
                        this.badgeDAO.save(b);
                    } else {
                        logger.warn("Skipping malformed line in badges.txt: " + line);
                    }
                }
            }
            logger.info("Badges catalog initialized in MariaDB from badges.txt with " + this.badgeDAO.count() + " badges.");
        } catch (Exception e) {
            logger.error("Error reading badges.txt", e);
        }
    }

    private void grantBadgeIfMissing(int userId, String code) {
        Badge badge = this.badgeDAO.findByCode(code);
        if (badge == null) {
            logger.warn("Badge code not found in catalog: " + code);
            return;
        }
        if (!this.userBadgeDAO.hasBadge(userId, badge.getId())) {
            this.userBadgeDAO.save(new UserBadge(userId, badge.getId()));
            logger.info("Granted badge '" + code + "' to userId=" + userId);
        }
    }

    private void evaluateAndGrantBadges(User user) {
        if (user == null) return;
        int userId = user.getIdUser();

        // Exemples provisionals de lògica d'assignació:
        if (this.passedMinigameDAO.findByUserId(userId).size() >= 1) {
            grantBadgeIfMissing(userId, "FIRST_MINIGAME");
        }
        if (user.getEcts() >= ECTS_TO_GRADUATE / 2) {
            grantBadgeIfMissing(userId, "HALF_ECTS");
        }
        if (user.isGraduated()) {
            grantBadgeIfMissing(userId, "GRADUATED");
        }
        if (this.cafeteriaItemDAO.findOrdersByUserId(userId).size() >= 3) {
            grantBadgeIfMissing(userId, "COFFEE_LOVER");
        }
    }

    @Override
    public List<Badge> getBadges(String userId) {
        List<Badge> badges = new ArrayList<>();
        if (userId == null || userId.trim().isEmpty()) {
            return badges;
        }

        User user = null;
        try {
            int parsedId = Integer.parseInt(userId.trim());
            user = this.userDAO.findById(parsedId);
        } catch (NumberFormatException ignored) {
            user = this.userDAO.findByUsername(userId.trim());
        }

        if (user == null) {
            logger.warn("getBadges: user not found -> " + userId);
            return badges;
        }

        evaluateAndGrantBadges(user);

        List<UserBadge> unlocked = this.userBadgeDAO.findByUserId(user.getIdUser());
        for (UserBadge ub : unlocked) {
            Badge badge = this.badgeDAO.findById(ub.getBadgeId());
            if (badge != null) {
                badges.add(badge);
            }
        }

        return badges;
    }
    @Override
    public List<Badge> getBadgesCatalog() {
        List<Badge> catalog = this.badgeDAO.findAll();
        logger.info("Fetching badges catalog from MariaDB (" + catalog.size() + " badges).");
        return catalog;
    }

    // =========================================================================
    // 6. RANKING
    // =========================================================================

    @Override
    public List<RankingDTO> getRanking() {
        List<User> users = this.userDAO.findAll();

        List<User> graduated = new java.util.ArrayList<>();
        List<User> inProgress = new java.util.ArrayList<>();

        for (User u : users) {
            if (u.isGraduated()) {
                graduated.add(u);
            } else {
                inProgress.add(u);
            }
        }

        // Graduats: ordenats per data de graduació (més recents primer; nulls al final)
        graduated.sort((a, b) -> {
            String da = a.getGraduationDate();
            String db = b.getGraduationDate();
            if (da == null && db == null) return Integer.compare(b.getCoins(), a.getCoins());
            if (da == null) return 1;
            if (db == null) return -1;
            int cmp = db.compareTo(da);
            return cmp != 0 ? cmp : a.getUsername().compareToIgnoreCase(b.getUsername());
        });

        // En curs: per ECTS descendent, després monedes i finalment nom
        inProgress.sort((a, b) -> {
            int cmp = Integer.compare(b.getEcts(), a.getEcts());
            if (cmp != 0) return cmp;
            cmp = Integer.compare(b.getCoins(), a.getCoins());
            return cmp != 0 ? cmp : a.getUsername().compareToIgnoreCase(b.getUsername());
        });

        List<RankingDTO> result = new java.util.ArrayList<>();
        int pos = 1;
        for (User u : graduated) {
            result.add(new RankingDTO(pos++, u.getUsername(), u.getEcts(), u.getCoins(), true, u.getGraduationDate()));
        }
        pos = 1;
        for (User u : inProgress) {
            result.add(new RankingDTO(pos++, u.getUsername(), u.getEcts(), u.getCoins(), false, u.getGraduationDate()));
        }
        return result;
    }
}
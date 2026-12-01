package edu.upc.dsa.domain.repository;

import edu.upc.dsa.domain.dao.CafeteriaItemDAO;
import edu.upc.dsa.domain.dao.CafeteriaItemDAOImpl;
import edu.upc.dsa.domain.dao.UserDAO;
import edu.upc.dsa.domain.dao.UserDAOImpl;
import edu.upc.dsa.domain.models.*;
import edu.upc.dsa.exceptions.BadRequestException;
import edu.upc.dsa.exceptions.ConflictException;
import edu.upc.dsa.exceptions.NotFoundException;
import edu.upc.dsa.exceptions.UnauthorizedException;
import org.apache.log4j.Logger;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameManagerImpl implements GameManager {

    private static GameManager instance;
    private static final Logger logger = Logger.getLogger(GameManagerImpl.class);

    private UserDAO userDAO;
    private CafeteriaItemDAO cafeteriaItemDAO;
    private Map<String, Integer> sessions; // Maps session token -> idUser (int)

    private GameManagerImpl() {
        this.userDAO = new UserDAOImpl();
        this.cafeteriaItemDAO = new CafeteriaItemDAOImpl();
        this.sessions = new HashMap<>();
        this.initCafeteriaItems();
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
                        // parts[0] era l'ID antic ("caf_1"), ara l'ID el genera MariaDB automàticament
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

        User newUser = new User(
                credentials.getUsername().trim(),
                credentials.getEmail().trim(),
                credentials.getPassword()
        );

        this.userDAO.save(newUser);
        logger.info("User registered successfully in MariaDB: " + newUser.getUsername() + " (ID: " + newUser.getIdUser() + ")");
        return newUser;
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

        if (!foundUser.getPassword().equals(credentials.getPassword())) {
            logger.warn("Login failed: invalid password for user -> " + credentials.getUsername());
            throw new UnauthorizedException("Invalid password.");
        }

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
        return user;
    }

    @Override
    public AuthResponse loginWithToken(Credentials credentials) throws BadRequestException, NotFoundException, UnauthorizedException {
        User foundUser = this.loginUser(credentials);
        String token = java.util.UUID.randomUUID().toString();
        this.sessions.put(token, foundUser.getIdUser());
        logger.info("Token generated for user " + foundUser.getUsername() + ": " + token);
        return new AuthResponse(token, foundUser);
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
        return user;
    }

    @Override
    public void deleteUserByToken(String authHeader) throws UnauthorizedException {
        User userToDelete = this.getUserByToken(authHeader);
        int idUser = userToDelete.getIdUser();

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
        this.userDAO.deleteAll();
        this.cafeteriaItemDAO.deleteAll();
        this.initCafeteriaItems();
        this.sessions.clear();
        logger.info("GameManager state cleared (MariaDB tables emptied) and cafeteria items re-initialized.");
    }
}
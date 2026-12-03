package edu.upc.dsa.db.orm;

import edu.upc.dsa.domain.models.User;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;

public class ORMTest {

    @Test
    public void crudUserTest() {
        Session session = FactorySession.openSession();
        Assert.assertNotNull("La sessió amb MariaDB no s'ha pogut obrir", session);

        try {
            // 1. SAVE (INSERT)
            User u = new User("test_orm_user", "test_orm@upc.edu", "secret123");
            session.save(u);
            Assert.assertTrue("L'ID autogenerat ha de ser > 0", u.getIdUser() > 0);

            // 2. GET (SELECT per ID)
            User recuperat = (User) session.get(User.class, u.getIdUser());
            Assert.assertNotNull(recuperat);
            Assert.assertEquals("test_orm_user", recuperat.getUsername());

            // 3. FIND ALL amb filtre (SELECT WHERE)
            HashMap<String, Object> params = new HashMap<>();
            params.put("email", "test_orm@upc.edu");
            List<User> trobats = session.findAll(User.class, params);
            Assert.assertEquals(1, trobats.size());

            // 4. UPDATE
            recuperat.setCoins(99);
            session.update(recuperat);
            User actualitzat = (User) session.get(User.class, u.getIdUser());
            Assert.assertEquals(99, actualitzat.getCoins());

            // 5. DELETE (netegem l'usuari de prova)
            session.delete(actualitzat);
            User esborrat = (User) session.get(User.class, u.getIdUser());
            Assert.assertNull(esborrat);

        } finally {
            session.close();
        }
    }
}
package edu.upc.dsa.db.orm;

import edu.upc.dsa.domain.models.CafeteriaItem;
import edu.upc.dsa.domain.models.User;
import edu.upc.dsa.util.QueryHelper;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;

public class QueryHelperTest {

    @Test
    public void testQueryINSERT() {
        User u = new User("juan", "juan@upc.edu", "1234");
        Assert.assertEquals(
                "INSERT INTO User (idUser, username, email, password, ects, energy, coins, isGraduated) VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                QueryHelper.createQueryINSERT(u)
        );
    }

    @Test
    public void testQueryINSERT2() {
        CafeteriaItem item = new CafeteriaItem("Cafè", 3, 15);
        Assert.assertEquals(
                "INSERT INTO CafeteriaItem (idItem, name, priceCoins, energyRecovery) VALUES (?, ?, ?, ?)",
                QueryHelper.createQueryINSERT(item)
        );
    }

    @Test
    public void testQuerySELECT() {
        Assert.assertEquals(
                "SELECT * FROM User WHERE idUser = ?",
                QueryHelper.createQuerySELECT(User.class, "idUser")
        );
    }
    @Test
    public void testQueryFindAll() {
        HashMap<String, Object> hs = new HashMap<>();
        hs.put("username", "toni");

        Assert.assertEquals(
                "SELECT * FROM User WHERE 1=1 AND username = ?",
                QueryHelper.createSelectFindAll(User.class, hs)
        );
    }
}
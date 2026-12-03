package edu.upc.dsa.db.orm;

import edu.upc.dsa.domain.models.CafeteriaItem;
import edu.upc.dsa.domain.models.User;
import edu.upc.dsa.util.ObjectHelper;
import org.junit.Assert;
import org.junit.Test;

public class ObjectHelperTest {

    @Test
    public void setterTest() {
        User u = new User("antic", "antic@upc.edu", "1234");

        ObjectHelper.setter(u, "username", "Pepito");
        ObjectHelper.setter(u, "coins", 150);

        Assert.assertEquals("Pepito", u.getUsername());
        Assert.assertEquals(150, u.getCoins());
    }

    @Test
    public void getterTest() {
        CafeteriaItem item = new CafeteriaItem("Entrepà de fuet", 10, 40);

        String name = (String) ObjectHelper.getter(item, "name");
        int price = (int) ObjectHelper.getter(item, "priceCoins");

        Assert.assertEquals("Entrepà de fuet", name);
        Assert.assertEquals(10, price);
    }
}
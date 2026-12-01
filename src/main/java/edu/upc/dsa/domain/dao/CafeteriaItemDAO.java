package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.*;
import java.util.List;

public interface CafeteriaItemDAO {
    CafeteriaItem save(CafeteriaItem item);
    CafeteriaItem findById(int id);
    CafeteriaItem findByName(String name);
    List<CafeteriaItem> findAll();
    int count();
    void deleteAll();
    // Mètodes per a les comandes (historial)
    void saveOrder(CafeteriaOrder order);
    List<CafeteriaOrder> findOrdersByUserId(int userId);
}
package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.User;
import java.util.List;

public interface UserDAO {
    User save(User user);
    User findById(int id);
    User findByUsername(String username);
    User findByEmail(String email);
    User update(User user);
    void delete(User user);
    List<User> findAll();
    int count();
    void deleteAll();
}
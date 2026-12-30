package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.Badge;
import java.util.List;

public interface BadgeDAO {
    Badge save(Badge badge);
    Badge findById(int id);
    Badge findByCode(String code);
    List<Badge> findAll();
    int count();
    void delete(Badge badge);
    void deleteAll();
}
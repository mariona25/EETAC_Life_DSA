package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.UserBadge;
import java.util.List;

public interface UserBadgeDAO {
    UserBadge save(UserBadge userBadge);
    List<UserBadge> findByUserId(int userId);
    boolean hasBadge(int userId, int badgeId);
    void deleteByUserId(int userId);
    void deleteAll();
}
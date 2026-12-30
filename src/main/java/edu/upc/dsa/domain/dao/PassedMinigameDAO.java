package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.PassedMinigame;
import java.util.List;

public interface PassedMinigameDAO {
    PassedMinigame save(PassedMinigame passedMinigame);
    PassedMinigame findById(int id);
    List<PassedMinigame> findAll();
    List<PassedMinigame> findByUserId(int userId);
    boolean hasPassed(int userId, int minigameId);
    void delete(PassedMinigame passedMinigame);
    void deleteByUserId(int userId);
    void deleteAll();
}
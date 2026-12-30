package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.Minigame;
import java.util.List;

public interface MinigameDAO {
    Minigame save(Minigame minigame);
    Minigame findById(int id);
    Minigame findByName(String name);
    List<Minigame> findAll();
    int count();
    void delete(Minigame minigame);
    void deleteAll();
}
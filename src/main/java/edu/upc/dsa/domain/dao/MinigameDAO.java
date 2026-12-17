package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.Minigame;
import edu.upc.dsa.domain.models.PassedMinigame;
import java.util.List;

public interface MinigameDAO {
    Minigame save(Minigame minigame);
    Minigame findById(int id);
    List<Minigame> findAll();
    int count();
    void deleteAll();

    // Mètodes per als minijocs aprovats per cada usuari
    void savePassedMinigame(PassedMinigame passed);
    List<PassedMinigame> findPassedByUserId(int userId);
    void deleteAllPassed();
}
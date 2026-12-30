package edu.upc.dsa.domain.dao;

import edu.upc.dsa.db.orm.FactorySession;
import edu.upc.dsa.db.orm.Session;
import edu.upc.dsa.domain.models.PassedMinigame;

import java.util.HashMap;
import java.util.List;

public class PassedMinigameDAOImpl implements PassedMinigameDAO {

    @Override
    public PassedMinigame save(PassedMinigame passedMinigame) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(passedMinigame);
            return passedMinigame;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public PassedMinigame findById(int id) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return (PassedMinigame) session.get(PassedMinigame.class, id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<PassedMinigame> findAll() {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return session.findAll(PassedMinigame.class);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<PassedMinigame> findByUserId(int userId) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("userId", userId);
            return session.findAll(PassedMinigame.class, params);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public boolean hasPassed(int userId, int minigameId) {
        for (PassedMinigame pm : findByUserId(userId)) {
            if (pm.getMinigameId() == minigameId) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void delete(PassedMinigame passedMinigame) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.delete(passedMinigame);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public void deleteByUserId(int userId) {
        for (PassedMinigame pm : findByUserId(userId)) {
            delete(pm);
        }
    }

    @Override
    public void deleteAll() {
        for (PassedMinigame pm : findAll()) {
            delete(pm);
        }
    }
}
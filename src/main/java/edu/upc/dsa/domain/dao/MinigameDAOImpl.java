package edu.upc.dsa.domain.dao;

import edu.upc.dsa.db.orm.FactorySession;
import edu.upc.dsa.db.orm.Session;
import edu.upc.dsa.domain.models.Minigame;
import edu.upc.dsa.domain.models.PassedMinigame;

import java.util.HashMap;
import java.util.List;

public class MinigameDAOImpl implements MinigameDAO {

    @Override
    public Minigame save(Minigame minigame) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(minigame);
            return minigame;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public Minigame findById(int id) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return (Minigame) session.get(Minigame.class, id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<Minigame> findAll() {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return session.findAll(Minigame.class);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public int count() {
        return findAll().size();
    }

    @Override
    public void deleteAll() {
        for (Minigame m : findAll()) {
            Session session = null;
            try {
                session = FactorySession.openSession();
                session.delete(m);
            } finally {
                if (session != null) session.close();
            }
        }
    }

    @Override
    public void savePassedMinigame(PassedMinigame passed) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(passed);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<PassedMinigame> findPassedByUserId(int userId) {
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
    public void deleteAllPassed() {
        Session session = null;
        try {
            session = FactorySession.openSession();
            for (PassedMinigame p : session.findAll(PassedMinigame.class)) {
                session.delete(p);
            }
        } finally {
            if (session != null) session.close();
        }
    }
}
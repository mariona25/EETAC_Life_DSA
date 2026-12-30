package edu.upc.dsa.domain.dao;

import edu.upc.dsa.db.orm.FactorySession;
import edu.upc.dsa.db.orm.Session;
import edu.upc.dsa.domain.models.Minigame;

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
    public Minigame findByName(String name) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("name", name.trim());
            List<Minigame> minigames = session.findAll(Minigame.class, params);
            return minigames.isEmpty() ? null : minigames.get(0);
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
    public void delete(Minigame minigame) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.delete(minigame);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public void deleteAll() {
        for (Minigame m : findAll()) {
            delete(m);
        }
    }
}
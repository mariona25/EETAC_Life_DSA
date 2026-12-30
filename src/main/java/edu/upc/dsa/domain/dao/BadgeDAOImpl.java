package edu.upc.dsa.domain.dao;

import edu.upc.dsa.db.orm.FactorySession;
import edu.upc.dsa.db.orm.Session;
import edu.upc.dsa.domain.models.Badge;

import java.util.HashMap;
import java.util.List;

public class BadgeDAOImpl implements BadgeDAO {

    @Override
    public Badge save(Badge badge) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(badge);
            return badge;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public Badge findById(int id) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return (Badge) session.get(Badge.class, id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public Badge findByCode(String code) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("code", code.trim());
            List<Badge> badges = session.findAll(Badge.class, params);
            return badges.isEmpty() ? null : badges.get(0);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<Badge> findAll() {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return session.findAll(Badge.class);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public int count() {
        return findAll().size();
    }

    @Override
    public void delete(Badge badge) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.delete(badge);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public void deleteAll() {
        for (Badge b : findAll()) {
            delete(b);
        }
    }
}
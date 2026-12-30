package edu.upc.dsa.domain.dao;

import edu.upc.dsa.db.orm.FactorySession;
import edu.upc.dsa.db.orm.Session;
import edu.upc.dsa.domain.models.UserBadge;

import java.util.HashMap;
import java.util.List;

public class UserBadgeDAOImpl implements UserBadgeDAO {

    @Override
    public UserBadge save(UserBadge userBadge) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(userBadge);
            return userBadge;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<UserBadge> findByUserId(int userId) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("userId", userId);
            return session.findAll(UserBadge.class, params);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public boolean hasBadge(int userId, int badgeId) {
        for (UserBadge ub : findByUserId(userId)) {
            if (ub.getBadgeId() == badgeId) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void deleteByUserId(int userId) {
        Session session = null;
        try {
            for (UserBadge ub : findByUserId(userId)) {
                Session s = FactorySession.openSession();
                try {
                    s.delete(ub);
                } finally {
                    s.close();
                }
            }
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public void deleteAll() {
        Session session = null;
        try {
            session = FactorySession.openSession();
            List<UserBadge> all = session.findAll(UserBadge.class);
            for (UserBadge ub : all) {
                session.delete(ub);
            }
        } finally {
            if (session != null) session.close();
        }
    }
}
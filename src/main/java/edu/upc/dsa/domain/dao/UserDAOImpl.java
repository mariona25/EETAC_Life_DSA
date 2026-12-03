package edu.upc.dsa.domain.dao;

import edu.upc.dsa.db.orm.FactorySession;
import edu.upc.dsa.db.orm.Session;
import edu.upc.dsa.domain.models.User;

import java.util.HashMap;
import java.util.List;

public class UserDAOImpl implements UserDAO {

    @Override
    public User save(User user) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(user);
            return user;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public User findById(int id) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return (User) session.get(User.class, id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public User findByUsername(String username) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("username", username.trim());
            List<User> users = session.findAll(User.class, params);
            return users.isEmpty() ? null : users.get(0);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public User findByEmail(String email) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("email", email.trim());
            List<User> users = session.findAll(User.class, params);
            return users.isEmpty() ? null : users.get(0);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public User update(User user) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.update(user);
            return user;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public void delete(User user) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.delete(user);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<User> findAll() {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return session.findAll(User.class);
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
        for (User u : findAll()) {
            delete(u);
        }
    }
}
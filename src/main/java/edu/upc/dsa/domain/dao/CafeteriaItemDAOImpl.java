package edu.upc.dsa.domain.dao;

import edu.upc.dsa.db.orm.FactorySession;
import edu.upc.dsa.db.orm.Session;
import edu.upc.dsa.domain.models.CafeteriaItem;
import edu.upc.dsa.domain.models.CafeteriaOrder;

import java.util.HashMap;
import java.util.List;

public class CafeteriaItemDAOImpl implements CafeteriaItemDAO {

    @Override
    public CafeteriaItem save(CafeteriaItem item) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(item);
            return item;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public CafeteriaItem findById(int id) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return (CafeteriaItem) session.get(CafeteriaItem.class, id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public CafeteriaItem findByName(String name) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("name", name.trim());
            List<CafeteriaItem> items = session.findAll(CafeteriaItem.class, params);
            return items.isEmpty() ? null : items.get(0);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<CafeteriaItem> findAll() {
        Session session = null;
        try {
            session = FactorySession.openSession();
            return session.findAll(CafeteriaItem.class);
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
        for (CafeteriaItem c : findAll()) {
            Session session = null;
            try {
                session = FactorySession.openSession();
                session.delete(c);
            } finally {
                if (session != null) session.close();
            }
        }
    }

    @Override
    public void saveOrder(CafeteriaOrder order) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.save(order);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<CafeteriaOrder> findOrdersByUserId(int userId) {
        Session session = null;
        try {
            session = FactorySession.openSession();
            HashMap<String, Object> params = new HashMap<>();
            params.put("userId", userId);
            return session.findAll(CafeteriaOrder.class, params);
        } finally {
            if (session != null) session.close();
        }
    }
}
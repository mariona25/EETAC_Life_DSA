package edu.upc.dsa.domain.dao;

import edu.upc.dsa.domain.models.CafeteriaItem;
import edu.upc.dsa.domain.models.CafeteriaOrder;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import java.util.List;

public class CafeteriaItemDAOImpl implements CafeteriaItemDAO {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("EETACLifePU");

    @Override
    public CafeteriaItem save(CafeteriaItem item) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(item);
            em.getTransaction().commit();
            return item;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public CafeteriaItem findById(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(CafeteriaItem.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public CafeteriaItem findByName(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM CafeteriaItem c WHERE LOWER(c.name) = LOWER(:name)", CafeteriaItem.class)
                    .setParameter("name", name.trim())
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<CafeteriaItem> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM CafeteriaItem c", CafeteriaItem.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public int count() {
        EntityManager em = emf.createEntityManager();
        try {
            Long total = em.createQuery("SELECT COUNT(c) FROM CafeteriaItem c", Long.class).getSingleResult();
            return total.intValue();
        } finally {
            em.close();
        }
    }

    @Override
    public void deleteAll() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            List<CafeteriaItem> all = em.createQuery("SELECT c FROM CafeteriaItem c", CafeteriaItem.class).getResultList();
            for (CafeteriaItem c : all) {
                em.remove(c);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void saveOrder(CafeteriaOrder order) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(order);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public List<CafeteriaOrder> findOrdersByUserId(int userId) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT o FROM CafeteriaOrder o WHERE o.userId = :userId ORDER BY o.orderDate DESC",
                            CafeteriaOrder.class)
                    .setParameter("userId", userId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
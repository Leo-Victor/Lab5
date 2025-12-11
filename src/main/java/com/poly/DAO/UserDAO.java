package com.poly.DAO;

import com.poly.enity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class UserDAO {
    // Helper để lấy EntityManager (Giả lập JpaUtil)
    private EntityManager getEntityManager() {
        return Persistence.createEntityManagerFactory("PolyOE").createEntityManager();
    }

    public User findById(String id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }
}
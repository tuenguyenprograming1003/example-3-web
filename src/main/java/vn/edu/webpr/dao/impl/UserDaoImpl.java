package vn.edu.webpr.dao.impl;

import vn.edu.webpr.dao.UserDao;
import vn.edu.webpr.model.User;
import vn.edu.webpr.util.EntityManagerUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

public class UserDaoImpl implements UserDao {

    @Override
    public User get(String username) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<User> q = em.createQuery("SELECT u FROM User u WHERE u.userName = :username", User.class);
            q.setParameter("username", username);
            return q.getSingleResult();
        } catch (NoResultException ex) {
            return null;
        } finally {
            if (em.isOpen()) em.close();
        }
    }
}

package vn.edu.webpr.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerUtil {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("defaultPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}


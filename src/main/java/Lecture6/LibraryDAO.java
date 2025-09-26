package Lecture6;

import jakarta.persistence.*;
import java.util.List;

public class LibraryDAO {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("db-unit");
    private EntityManager em = emf.createEntityManager();

    public void save(Object entity) {
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
    }

    public <T> T find(Class<T> clazz, Long id) {
        return em.find(clazz, id);
    }

    public <T> T update(T entity) {
        em.getTransaction().begin();
        T mergedEntity = em.merge(entity);
        em.getTransaction().commit();
        return mergedEntity;
    }

    public void delete(Object entity) {
        em.getTransaction().begin();
        if (!em.contains(entity)) {
            entity = em.merge(entity);
        }
        em.remove(entity);
        em.getTransaction().commit();
    }

    public void close() {
        em.close();
        emf.close();
    }
}
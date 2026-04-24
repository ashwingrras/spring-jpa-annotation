package org.example.jpa.dao;

import org.example.jpa.model.User;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.*;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void save(User user) {
        em.persist(user); // hibernate inbuild method
    }

    // ashish, vishu, moti
    // aashish, aashish

    // hibernate language
    public List<User> findAll() {
        return em.createQuery("from User", User.class).getResultList();
    }
}

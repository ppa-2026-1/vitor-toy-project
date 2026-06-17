package com.example.demo.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.repository.entity.TokenUser;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
@Repository
public class AuthRepository {

    private final EntityManager em;
    
    public AuthRepository(EntityManager em) {
        this.em = em;
    }
    
    public Optional<TokenUser> findByToken(String token) {
        try {
            TokenUser tokenUser = em.createQuery("FROM TokenUser t WHERE t.token = :token", TokenUser.class)
                    .setParameter("token", token)
                    .getSingleResult();
            return Optional.of(tokenUser);
        } catch (jakarta.persistence.NoResultException e) {
            return Optional.empty();
        }
    }

    public Optional<TokenUser> findByUserId(Integer userId) {
        try {
            TokenUser tokenUser = em.createQuery("FROM TokenUser t WHERE t.user.id = :userId", TokenUser.class)
                    .setParameter("userId", userId)
                    .getSingleResult();
            return Optional.of(tokenUser);
        } catch (jakarta.persistence.NoResultException e) {
            return Optional.empty();
        }
    }

    @Transactional
    public void save(TokenUser tokenUser) {
        if (tokenUser.getId() == null) {
            em.persist(tokenUser); // insert
        } else {
            em.merge(tokenUser); // update
        }
    }

    @Transactional
    public void delete(TokenUser tokenUser) {
        if (tokenUser.getId() != null) {
            em.remove(em.contains(tokenUser) ? tokenUser : em.merge(tokenUser));
        }
    }
}

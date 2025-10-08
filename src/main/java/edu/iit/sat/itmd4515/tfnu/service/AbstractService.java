/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Tripti FNU (A20503656)
 */
abstract class AbstractService<T> {

    @PersistenceContext(name = "itmd4515")
    protected EntityManager manager;

    protected final Class<T> entityClass;

    public AbstractService(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public void create(T entity) {
        // Service method is transactional by default through JTA.
        // Bean Validation is being called by PrePersist callback through JPA.
        // Automatic Bean Validation.
        manager.persist(entity);
        // Successful return from the method is equals to transactional commit.
    }

    public T read(Long id) {
        return manager.find(entityClass, id);
    }

    public void update(T entity) {
        // This method is also transactional
        // Automatic Bean Validation is invoked on PreUpdate callback
        manager.merge(entity);
        // Successful return from the method is equals to transactional commit.
    }

    public void delete(T entity) {
        // We first merge it to make it a managed entity.
        // If we pass a detatched or a non-entity then it throws IllegalArguementException
        manager.remove(manager.merge(entity));
    }

    protected List<T> findAll(String queryName) {

        List<T> customers = new ArrayList<>();
        customers = manager.createNamedQuery(queryName, entityClass).getResultList();
        return customers;
    }
}

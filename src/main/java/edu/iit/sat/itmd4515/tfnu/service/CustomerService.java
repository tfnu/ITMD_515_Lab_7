/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.service;

import edu.iit.sat.itmd4515.tfnu.domain.Customer;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Stateless
public class CustomerService {

    @PersistenceContext(name = "itmd4515")
    private EntityManager manager;

    public CustomerService() {
    }

    public void create(Customer customer) {
        // Service method is transactional by default through JTA.
        // Bean Validation is being called by PrePersist callback through JPA.
        // Automatic Bean Validation.
        manager.persist(customer);
        // Successful return from the method is equals to transactional commit.
    }
    
    public Customer read(Long id){
        return manager.find(Customer.class, id);
    }
    
    public void update(Customer customer){
        // This method is also transactional
        // Automatic Bean Validation is invoked on PreUpdate callback
        manager.merge(customer);
        // Successful return from the method is equals to transactional commit.
    }
    
    public void delete(Customer customer){
        // We first merge it to make it a managed entity.
        // If we pass a detatched or a non-entity then it throws IllegalArguementException
        manager.remove(manager.merge(customer));
    }
    
    public List<Customer> findAll(){
        
        List<Customer> customers = new ArrayList<>();
        customers = manager.createQuery("Select customer from Customer customer", Customer.class).getResultList();
        return customers;
    }

}

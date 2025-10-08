/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.service;

import edu.iit.sat.itmd4515.tfnu.domain.Product;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Stateless()
public class ProductService extends AbstractService<Product> {
    
    @PersistenceContext(name = "itmd4515PU")
    private EntityManager em;

    public ProductService() {
        super(Product.class);
    }
    
    public Product createAndReturnProduct(Product p){
        em.persist(p);
        em.flush();
        return p;
    }
    
    public List<Product> findAll(){
        return super.findAll("Product.findAll");
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.web;

import edu.iit.sat.itmd4515.tfnu.domain.Product;
import edu.iit.sat.itmd4515.tfnu.domain.ProductType;
import edu.iit.sat.itmd4515.tfnu.service.ProductService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.util.logging.Logger;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Named
@RequestScoped
public class ProductController {

    private static final Logger LOG = Logger.getLogger(ProductController.class.getName());

    private Product product;
    
    @EJB ProductService productService;

    public ProductController() {
    }

    @PostConstruct
    private void postConstruct() {
        LOG.info("ProductController.postConstruct() -> Initializing Product Model");
        
        product = new Product();
    }

    // action method
    
    public String saveProduct(){
        
        LOG.info("ProductController.saveProduct() -> Invoking the application on button click");
        LOG.info("Product Model has following values");
        LOG.info("\t" + product.toString());
        
        productService.create(product);
        
        LOG.info("Product Model has the following values after saving to the database.");
        
        LOG.info("\t" + product.toString() );
        
        return "confirmation.xhtml";
    }
    
    // helper method
    
    public ProductType[] getAllProductTypes(){
        return ProductType.values();
    }
    
    
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

}

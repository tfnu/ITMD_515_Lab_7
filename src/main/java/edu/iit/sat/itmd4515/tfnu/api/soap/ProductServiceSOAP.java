/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.api.soap;

import edu.iit.sat.itmd4515.tfnu.domain.Product;
import edu.iit.sat.itmd4515.tfnu.domain.ProductType;
import edu.iit.sat.itmd4515.tfnu.service.ProductService;
import jakarta.ejb.EJB;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.logging.Logger;

/**
 *
 * @author Tripti FNU (A20503656)
 */

@WebService
public class ProductServiceSOAP {

    private static final Logger LOG = Logger.getLogger(ProductServiceSOAP.class.getName());    
    
    @EJB ProductService productSvc;

    public ProductServiceSOAP() {
    }
    
    @WebMethod
    public void createNewProduct(String name,String description, LocalDate createdAt, String unit, Integer size, BigDecimal unitPrice, ProductType type){
        
        productSvc.create(new Product(name, description, createdAt, unit, size, unitPrice, type));
    }
    
    
    
}

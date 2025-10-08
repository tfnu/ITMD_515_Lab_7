/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Tripti FNU (A20503656)
 */
public class ProductJPATest {

    private static EntityManagerFactory factory;
    private EntityManager manager;
    private EntityTransaction transaction;

    @BeforeAll
    public static void beforeAll() {

        factory = Persistence.createEntityManagerFactory("itmd4515testPU");

    }

    @BeforeEach
    public void beforeEach() {

        manager = factory.createEntityManager();
        transaction = manager.getTransaction();

        // An Insert Transaction
        transaction.begin();

        Product product = new Product("Coffee", "Colombian Coffee", LocalDate.now(), "lbs", 2000, new BigDecimal(20.00), ProductType.COFFEE);
        manager.persist(product);

        transaction.commit();

    }

    @Test
    public void createTest() {

        // Creating Test Data for the createTest
        transaction.begin();

        Product productToBeCreated = new Product("The Persistent Product", "Brazilian Coffee", LocalDate.now(), "lbs", 1500, new BigDecimal(15.00), ProductType.COFFEE);
        manager.persist(productToBeCreated);

        transaction.commit();
        
        transaction.begin();
        
        productToBeCreated.setName("The Product Came Back V2");
        
        transaction.commit();

        Assertions.assertNotNull(productToBeCreated.getId());
        System.out.println("createTest : Before Reading the Data " + productToBeCreated.toString());

        // Using named query to read data back from the database
        Product readBackFromDataBase = manager.createNamedQuery("Product.findByName", Product.class)
                .setParameter("name", productToBeCreated.getName())
                .getSingleResult();

        System.out.println("createTest : After Reading the Data " + readBackFromDataBase.toString());

        // Asserting with Java Class
        Assertions.assertEquals("The Product Came Back V2", readBackFromDataBase.getName());

        // Cleaning Up the Data
//        transaction.begin();
//        manager.remove(readBackFromDataBase);
//        transaction.commit();
        


    }

    @Test
    public void readTest() {

        // Read the Product record from the database
        Product product = manager.createNamedQuery("Product.findByName", Product.class)
                .setParameter("name", "Coffee")
                .getSingleResult();

        Assertions.assertEquals("Coffee", product.getName());

        System.out.println("readTest: " + product.toString());
    }

    @Test
    public void updateTest() {

        // Creating the test data for the update test
        transaction.begin();

        Product product = new Product("UPDATE_PRODUCT", "Darjeeling Tea", LocalDate.now(), "lbs", 1000, new BigDecimal(25.00), ProductType.TEA);
        manager.persist(product);

        transaction.commit();

        // Asserting that product is not null
        Assertions.assertNotNull(product);

        System.out.println("updateTest: After insert and before update " + product.toString());

        // Updating the Data in the Database
        transaction.begin();

        // Using named Query to fetch the data inserted for update test
        Product productToBeUpdated = manager.createNamedQuery("Product.findByName", Product.class)
                .setParameter("name", "UPDATE_PRODUCT")
                .getSingleResult();

        // Updating the object and persisting to database
        productToBeUpdated.setUnitPrice(new BigDecimal(40.00));

        transaction.commit();

        // Read the record back from the database to assert it
        Product readBackFromDatabase = manager.find(Product.class, productToBeUpdated.getId());

        // Asserting the updated Value
        Assertions.assertEquals(new BigDecimal(40.00), readBackFromDatabase.getUnitPrice());

        System.out.println("updateTest: After Update " + readBackFromDatabase.toString());

        // CleanUp of the data
        transaction.begin();

        manager.remove(readBackFromDatabase);

        transaction.commit();

    }

    @Test
    public void deleteTest() {

        // Creating data to delete
        transaction.begin();

        Product product = new Product("DELETE_ME", "Colombian Coffee", LocalDate.now(), "lbs", 2000, new BigDecimal(20.00), ProductType.COFFEE);
        manager.persist(product);

        transaction.commit();

        // Asserting the data in the Object.
        Assertions.assertNotNull(product.getId());

        // Printing the Data
        System.out.println("deleteTest: Product " + product.getName() + " with id " + product.getId().toString() + " has been inserted successfully.");

        // Deleting the inserted record.
        transaction.begin();

        manager.remove(product);

        transaction.commit();
        // Assertion to see whether the data has been deleted or not
        // Finding with JPA find method and Id attribute.
        Product readBackFromDB = manager.find(Product.class, product.getId());

        // Asserting that the data was not present in the database.
        assertNull(readBackFromDB);

    }

    @AfterEach
    public void afterEach() {

        transaction.begin();

        // Named Query
        Product product = manager.createNamedQuery("Product.findByName", Product.class)
                .setParameter("name", "Coffee")
                .getSingleResult();
        manager.remove(product);

        transaction.commit();
    }

    @AfterAll
    public static void afterAll() {
    }
}

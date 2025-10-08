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
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Tripti FNU (A20503656)
 */
public class ProductJPARelationshipTest {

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
    public void testOneToOneuniDirectionalOrder_OrderDetailRelationship() {
        Orders order = new Orders(LocalDate.now(), LocalTime.now(), OrderType.SMALL);
        OrderDetail orderDetail = new OrderDetail(new BigDecimal(500.00), new BigDecimal(4500.00));

        orderDetail.setOrder(order);

        transaction.begin();
        manager.persist(order);
        manager.persist(orderDetail);

        transaction.commit();

        //Clean up the test Data
        transaction.begin();
        manager.remove(orderDetail);
        manager.remove(order);
        transaction.commit();

        // Asserting the order_id of order and order_detail table.
        Assertions.assertEquals(order.getId(), orderDetail.getOrder().getId());

    }

    @Test
    public void testManyToManyBidirectionalSupplierProductRelationship() {

        Supplier supplier = new Supplier("TEST_SUPPLIER", "tfnu@hawk.iit.edu");
        Product product = new Product("TEST_COFFEE", "Colombian Coffee", LocalDate.now(), "lbs", 2000, new BigDecimal(20.00), ProductType.COFFEE);

        // First Case : We are not doing anything in our application code to "manage"
        // the relationship. what happens?
        // ..
        // Enttities are persisted. But the relationship was not recorded.
        // Second Case : Managing the inverse side and not the owning side.
        // What happens
        // The entities are persisted, but no relationship is recorded in the db
        // in the Supplier_Products table.
        // uncomment the second case
        // product.getSuppliers().add(supplier);
        // Third Case: When we manage the owning side.
        // Managing the relationship from owning side.
        // ...
        // We see the relationship recorded in the database. further navigating from both sides at
        // application layer.
        // ..
        // We see that the owning side Supplier has data in the collection.
        //  but not the Inverse side.
        // Uncomment the third case.
        // supplier.getProducts().add(product);
        // Fourth Case: Managing the data from both Owning and Inverse Sides.
        // What happens in this case?
        // ...
        // We see that the data has been persisted to Supplier_Products table
        // Also the collection has the data in the Application layers as well.
        // product.getSuppliers().add(supplier);
        // supplier.getProducts().add(product);
        // Using the helper method created.
        supplier.addProduct(product);

        transaction.begin();
        manager.persist(product);
        manager.persist(supplier);
        transaction.commit();

        System.out.println("Navigating the relationship from the Owning side: " + supplier.getProducts().toString());
        System.out.println("Navigating the relationship from the Inverse side: " + product.getSuppliers().toString());

        Assertions.assertEquals(1, supplier.getProducts().size());
        Assertions.assertTrue(supplier.getProducts().size() == 1);

        Assertions.assertEquals(1, product.getSuppliers().size());
        Assertions.assertTrue(product.getSuppliers().size() == 1);

        // Clean Up the Test Data
        transaction.begin();

        // By using the helper methods
        // Unsetting the relationship
        supplier.removeProduct(product);

        // removing the non-owning entity
        manager.remove(product);

        // removing the owning entity
        manager.remove(supplier);

        transaction.commit();

    }

    @Test
    public void testManyToManyBidirectionalCustomerProductRelationship() {

        Customer customer = new Customer("TEST_CUSTOMER", "tfnu@hawk.iit.edu");
        Product product = new Product("TEST_COFFEE", "Colombian Coffee", LocalDate.now(), "lbs", 2000, new BigDecimal(20.00), ProductType.COFFEE);

        // Creating an orderList
        List<Orders> orderList = new ArrayList<>();

        // Creating an order
        Orders order = new Orders(LocalDate.now(), LocalTime.now(), OrderType.SMALL);

        // Adding order to the order list
        orderList.add(order);

        // Adding the lost of orders to the customer
        // Implementing oneToMany relationship.
        customer.setOrders(orderList);

        // ...
        // We see that the data has been persisted to Supplier_Products table
        // Also the collection has the data in the Application layers as well.
        // product.getSuppliers().add(supplier);
        // supplier.getProducts().add(product);
        // Using the helper method created.
        customer.addProduct(product);

        transaction.begin();
        manager.persist(product);
        manager.persist(order);
        manager.persist(customer);
        transaction.commit();

        System.out.println("Navigating the relationship from the Owning side: " + customer.getProducts().toString());
        System.out.println("Navigating the relationship from the Inverse side: " + product.getCustomers().toString());

        Assertions.assertEquals(1, customer.getProducts().size());
        Assertions.assertTrue(customer.getProducts().size() == 1);

        Assertions.assertEquals(1, product.getCustomers().size());
        Assertions.assertTrue(product.getCustomers().size() == 1);

        // Clean Up the Test Data
        transaction.begin();

        // By using the helper methods
        // Unsetting the relationship
        customer.removeProduct(product);

        // removing the non-owning entity
        manager.remove(product);

        // removing the order
        manager.remove(order);

        // removing the owning entity
        manager.remove(customer);

        transaction.commit();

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

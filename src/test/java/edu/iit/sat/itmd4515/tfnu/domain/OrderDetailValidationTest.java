/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.math.BigDecimal;
import java.util.Set;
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
public class OrderDetailValidationTest {

    private static Validator validator;

    @BeforeAll
    public static void beforeAll() {

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @BeforeEach
    public void beforeEach() {
    }
    
    @Test
    public void OrderDetailNotValid_NullFields() {

        // Creating new Customer
        
        OrderDetail c = new OrderDetail(null, null);
        
        // Validate the data
        Set<ConstraintViolation<OrderDetail>> violations = validator.validate(c);

        for (ConstraintViolation<OrderDetail> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(2, violations.size());
    }

    @Test
    public void orderDetailNotValid_NullTotal() {

        OrderDetail c = new OrderDetail(new BigDecimal(50.00), null);
        
        // Validate the data
        Set<ConstraintViolation<OrderDetail>> violations = validator.validate(c);

        for (ConstraintViolation<OrderDetail> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(1, violations.size());
    }

    @Test
    public void orderDetailNotValid_NullDiscount() {

        OrderDetail c = new OrderDetail(null, new BigDecimal(5000.00));
        
        // Validate the data
        Set<ConstraintViolation<OrderDetail>> violations = validator.validate(c);

        for (ConstraintViolation<OrderDetail> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(1, violations.size());
    }

        @Test
    public void validOrderDetail() {

        OrderDetail c = new OrderDetail(new BigDecimal(50.00), new BigDecimal(5000.00));
        
        // Validate the data
        Set<ConstraintViolation<OrderDetail>> violations = validator.validate(c);

        for (ConstraintViolation<OrderDetail> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(0, violations.size());
    }


    @AfterEach
    public void afterEach() {
    }

    @AfterAll
    public static void afterAll() {
    }
}

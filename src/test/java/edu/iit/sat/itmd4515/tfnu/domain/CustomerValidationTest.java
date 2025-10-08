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
import java.time.LocalDate;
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
public class CustomerValidationTest {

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
    public void customerNotValid_oneLetteredName() {

        // Creating new Customer
        
        Customer c = new Customer("F", "tfnu@hawk.iit.edu");
        
        // Validate the data
        Set<ConstraintViolation<Customer>> violations = validator.validate(c);

        for (ConstraintViolation<Customer> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(1, violations.size());
    }

    @Test
    public void customerNotValid_InValidEmail() {

        Customer c = new Customer("Test", "NOT_VALID_EMAIL");
        
        // Validate the data
        Set<ConstraintViolation<Customer>> violations = validator.validate(c);

        for (ConstraintViolation<Customer> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(1, violations.size());
    }

    @Test
    public void validCustomerTest() {

        Customer c = new Customer("Test", "test@gmail.com");
        
        // Validate the data
        Set<ConstraintViolation<Customer>> violations = validator.validate(c);

        for (ConstraintViolation<Customer> violation : violations) {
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

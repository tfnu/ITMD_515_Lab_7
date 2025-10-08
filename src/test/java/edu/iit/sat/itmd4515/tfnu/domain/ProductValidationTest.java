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
public class ProductValidationTest {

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
    public void productIsValid_pastOrPresentCreationDate() {

        // Creating new Product Object
        Product pro = new Product("FUTURE_DATED_PRODUCT", "Test Product", LocalDate.now(), "lbs", 2000, new BigDecimal(27.00), ProductType.COFFEE);

        // Validate the data
        Set<ConstraintViolation<Product>> violations = validator.validate(pro);

        for (ConstraintViolation<Product> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(0, violations.size());
    }

    @Test
    public void productNotValid_futureCreationDate() {

        // Creating new Product Object
        Product pro = new Product("FUTURE_DATED_PRODUCT", "Test Product", LocalDate.of(2024, 8, 15), "lbs", 2000, new BigDecimal(27.00), ProductType.COFFEE);

        // Validate the data
        Set<ConstraintViolation<Product>> violations = validator.validate(pro);

        for (ConstraintViolation<Product> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assert pass or fail
        Assertions.assertEquals(1, violations.size());
        Assertions.assertEquals("Future Date is not allowed.", violations.iterator().next().getMessage());
    }

    @Test
    public void productNotValid_productNameNotBlank() {

        Product nullIdProduct = new Product("", "Test Product", LocalDate.now(), "lbs", 2000, new BigDecimal(27.00), ProductType.COFFEE);

        // Validate the data
        Set<ConstraintViolation<Product>> violations = validator.validate(nullIdProduct);

        for (ConstraintViolation<Product> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assertion Pass or failed
        Assertions.assertEquals(1, violations.size());

        Assertions.assertEquals("Blank Value is not allowed in name field.", violations.iterator().next().getMessage());
    }

    @Test
    public void productNotValid_unitNotNull() {

        Product nullUnitProduct = new Product("TEST_FOR_UNIT", "Test Product", LocalDate.now(), null, 2000, new BigDecimal(27.00), ProductType.COFFEE);

        // Validate the data
        Set<ConstraintViolation<Product>> violations = validator.validate(nullUnitProduct);

        for (ConstraintViolation<Product> violation : violations) {
            System.out.println(violation.toString());
        }

        // Assertion Pass or failed
        Assertions.assertEquals(1, violations.size());

        Assertions.assertEquals("Unit can't be null.", violations.iterator().next().getMessage());
    }

    @AfterEach
    public void afterEach() {
    }

    @AfterAll
    public static void afterAll() {
    }
}

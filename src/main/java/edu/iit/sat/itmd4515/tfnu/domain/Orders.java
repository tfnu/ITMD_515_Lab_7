/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Entity
@Table(name = "ORDERS")
@NamedQuery(name = "Orders.findAll", query = "Select o from Orders o")
public class Orders extends AbstractEntity {

    @NotNull
    @Column(name = "ORDER_DATE")
    private LocalDate orderDate;

    @NotNull
    @Column(name = "ORDER_TIME")
    private LocalTime orderTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "ORDER_TYPE")
    private OrderType orderType;

    // A bi-directional relationship between Orders (owning side) and Customer (Inverse side).
    @ManyToOne
    @JoinColumn(name = "CUSTOMER_ID")
    private Customer customer;

    // uni-directional relationship between Orders(owning side) and Product (Inverse side).
    @ManyToOne
    @JoinColumn(name = "PRODUCT_ID")
    private Product product;

    public Orders(LocalDate orderDate, LocalTime orderTime, OrderType orderType) {
        this.orderDate = orderDate;
        this.orderTime = orderTime;
        this.orderType = orderType;
    }

    // Default Constructor
    public Orders() {
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public LocalTime getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(LocalTime orderTime) {
        this.orderTime = orderTime;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + Objects.hashCode(this.id);
        return hash;
    }

    // Helper Method
    // Relationship Helper methods.
    public void addCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer = customer;
        }

        if (!customer.getOrders().contains(this)) {
            customer.getOrders().add(this);
        }

    }

    // Remove Helper Method.
    public void removeCustomer(Customer cust) {
        if (this.customer.equals(cust)) {
            customer = null;
        }
        if (cust.getOrders().contains(this)) {
            cust.getOrders().remove(this);
        }
    }

    // Helper method to create a new Order
    // Order is going to be placed by Customer, for a Product
    public void buildOrder(Customer c, Product p) {
        this.customer = c;
        this.product = p;

        if (!c.getOrders().contains(this)) {
            c.getOrders().add(this);
        }
        
        if (!c.getProducts().contains(p)){
            c.getProducts().add(p);
        }
    }
    
    // Helper method to cancel an Order
    public void deleteOrder(Customer c, Product p){
        
        if(c.getOrders().contains(this)){
            c.getOrders().remove(this);
        }
        
        if(c.getProducts().contains(p)){
            c.getProducts().remove(p);
        }
        
        this.product = null;
        this.customer = null;
    }
    

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Orders other = (Orders) obj;
        if ((this.id == null) || (other.id == null)) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Orders{" + "id=" + id + ", orderDate=" + orderDate + ", orderTime=" + orderTime + ", orderType=" + orderType + '}';
    }
}

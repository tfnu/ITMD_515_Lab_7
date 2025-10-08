/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Entity
@Table(name = "CUSTOMER")
@NamedQuery(name = "Customer.findAll", query = "Select customer from Customer customer")
public class Customer extends AbstractEntity {

    @Size(min = 2, max = 30)
    @Column(name = "CUSTOMER_NAME")
    private String name;

    @Email(message = "Not a Valid Email")
    @Column(name = "CUSTOMER_EMAIL")
    private String email;

    @OneToMany(mappedBy = "customer")
    private List<Orders> orders;

    // bi-directional ManyToMany relationship between Customer (Owning side) and Product (Inverse Side).
    @ManyToMany
    @JoinTable(name = "CUSTOMER_PRODUCTS",
            joinColumns = @JoinColumn(name = "CUSTOMER_ID"),
            inverseJoinColumns = @JoinColumn(name = "PRODUCT_ID"))
    private List<Product> products = new ArrayList<>();

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Customer() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Orders> getOrders() {
        return orders;
    }

    public void setOrders(List<Orders> orders) {
        this.orders = orders;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    // Helper Method
    // Relationship Helper methods.
    public void addProduct(Product product) {
        if (!this.products.contains(product)) {
            this.products.add(product);
        }

        if (!product.getCustomers().contains(this)) {
            product.getCustomers().add(this);
        }

    }

    // Remove Helper Method.
    public void removeProduct(Product pro) {
        if (this.products.contains(pro)) {
            this.products.remove(pro);
        }
        if (pro.getCustomers().contains(this)) {
            pro.getCustomers().remove(this);
        }
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + Objects.hashCode(this.id);
        return hash;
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
        final Customer other = (Customer) obj;
        if ((this.id == null) || (other.id == null)) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", name=" + name + ", email=" + email + '}';
    }
}

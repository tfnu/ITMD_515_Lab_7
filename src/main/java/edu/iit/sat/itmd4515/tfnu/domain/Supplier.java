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
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Entity
@Table(name = "SUPPLIER")
@NamedQuery(name = "Supplier.findAll", query = "Select s from Supplier s")
public class Supplier extends AbstractEntity {

    @NotBlank
    @Column(name = "SUPPLIER_NAME")
    private String name;

    @Email
    @Column(name = "SUPPLIER_EMAIL")
    private String email;

    // bi-directional ManyToMany relationship between Supplier (Owning side) and Product (Inverse Side).
    @ManyToMany
    @JoinTable(name = "SUPPLIER_PRODUCTS",
            joinColumns = @JoinColumn(name = "SUPPLIER_ID"),
            inverseJoinColumns = @JoinColumn(name = "PRODUCT_ID"))
    private List<Product> products = new ArrayList<>();

    public Supplier(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Supplier() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    // Helper Methods
    // Relationship helper methods.
    public void addProduct(Product product) {
        if (!this.products.contains(product)) {
            this.products.add(product);
        }

        if (!product.getSuppliers().contains(this)) {
            product.getSuppliers().add(this);
        }

    }

    // Remove Helper Method.
    public void removeProduct(Product pro) {
        if (this.products.contains(pro)) {
            this.products.remove(pro);
        }
        if (pro.getSuppliers().contains(this)) {
            pro.getSuppliers().remove(this);
        }
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 47 * hash + Objects.hashCode(this.id);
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
        final Supplier other = (Supplier) obj;

        if ((this.id == null) || (other.id == null)) {
            return false;
        }

        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Supplier{" + "id=" + id + ", name=" + name + ", email=" + email + '}';
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Entity
@Table(name = "PRODUCT")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@NamedQuery(name = "Product.findByName", query = "Select p from Product p where p.name = :name")
@NamedQuery(name = "Product.findAll", query = "Select p from Product p")
public class Product extends AbstractEntity {

    @NotBlank(message = "Blank Value is not allowed in name field.")
    @NotNull(message = "Null Value is not allowed in name field.")
    @Column(name = "PRODUCT_NAME", nullable = false, unique = true)
    private String name;

    @Size(max = 250, message = "Description can't be longer than 250 characters.")
    @Column(name = "PRODUCT_DESCRIPTION")
    private String description;

    @NotNull
    @PastOrPresent(message = "Future Date is not allowed.")
    @Column(name = "CREATED_AT")
    private LocalDate createdAt;

    @NotNull(message = "Unit can't be null.")
    @Column(name = "PRODUCT_UNIT")
    private String unit;

    @NotNull
    @Column(name = "PRODUCT_QUANTITY")
    private Integer quantity;

    @NotNull
    @Column(name = "UNIT_PRICE")
    private BigDecimal unitPrice;

    @NotNull
    @Column(name ="PRODUCT_TYPE")
    @Enumerated(EnumType.STRING)
    private ProductType produtType;

    
    @XmlTransient
    @JsonbTransient
    // This is the inverse side
    @ManyToMany(mappedBy = "products")
    private List<Supplier> suppliers = new ArrayList<>();

    @XmlTransient
    @JsonbTransient
    // This is the inverse side
    @ManyToMany(mappedBy = "products")
    private List<Customer> customers = new ArrayList<>();

    public Product(String name, String description, LocalDate createdAt, String unit, Integer quantity, BigDecimal unitPrice, ProductType productType) {
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
        this.unit = unit;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.produtType = productType;
    }

    public Product() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public ProductType getProdutType() {
        return produtType;
    }

    public void setProdutType(ProductType produtType) {
        this.produtType = produtType;
    }

    public List<Supplier> getSuppliers() {
        return suppliers;
    }

    public void setSuppliers(List<Supplier> suppliers) {
        this.suppliers = suppliers;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + Objects.hashCode(this.id);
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
        final Product other = (Product) obj;

        if ((this.id == null) || (other.id == null)) {
            return false;
        }

        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Product{" + "id=" + id + ", name=" + name + ", description=" + description + ", createdAt=" + createdAt + ", unit=" + unit + ", quantity=" + quantity + ", unitPrice=" + unitPrice + ", produtType=" + produtType + '}';
    }

}

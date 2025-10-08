/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Objects;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Entity
@Table(name = "ORDER_DETAIL")
@NamedQuery(name = "OrderDetail.findAll", query = "Select od from OrderDetail od")
public class OrderDetail extends AbstractEntity {

    @NotNull
    private BigDecimal discount;

    @NotNull
    private BigDecimal total;

    // Uni-directional OneToOne relationship between Custmoer and Order
    @OneToOne
    @JoinColumn(name = "ORDER_ID")
    private Orders order;

    public OrderDetail(BigDecimal discount, BigDecimal total) {
        this.discount = discount;
        this.total = total;
    }

    public OrderDetail() {
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Orders getOrder() {
        return order;
    }

    public void setOrder(Orders order) {
        this.order = order;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 11 * hash + Objects.hashCode(this.id);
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
        final OrderDetail other = (OrderDetail) obj;
        if ((this.id == null) || (other.id == null)) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "OrderDetail{" + "id=" + id + ", discount=" + discount + ", total=" + total + '}';
    }

}

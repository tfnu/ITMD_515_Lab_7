/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.service;

import edu.iit.sat.itmd4515.tfnu.domain.Orders;
import jakarta.ejb.Stateless;
import java.util.List;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Stateless
public class OrdersService extends AbstractService<Orders> {

    public OrdersService() {
        super(Orders.class);
    }

    public List<Orders> findAll() {
        return super.findAll("Orders.findAll");
    }

}

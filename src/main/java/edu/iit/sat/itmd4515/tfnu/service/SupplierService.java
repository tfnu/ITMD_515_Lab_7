/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.service;

import edu.iit.sat.itmd4515.tfnu.domain.Supplier;
import jakarta.ejb.Stateless;
import java.util.List;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Stateless
public class SupplierService extends AbstractService<Supplier> {

    public SupplierService() {
        super(Supplier.class);
    }

    public List<Supplier> findAll() {
        return super.findAll("Supplier.findAll");
    }

}

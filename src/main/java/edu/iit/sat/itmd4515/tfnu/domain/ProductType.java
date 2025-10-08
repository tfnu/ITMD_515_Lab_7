/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

/**
 *
 * @author Tripti FNU (A20503656)
 */
public enum ProductType {
    TEA("Variety of Tea"), 
    COFFEE("Variety of Coffee"), 
    SUGAR("Refined Sugar"), 
    FLOUR("All Purpose Flour");
    
   
    private String description;

    private ProductType(String description) {
        this.description = description;
    }

        
    /**
     * Get the value of description
     *
     * @return the value of description
     */
    public String getDescription() {
        return description;
    }


}

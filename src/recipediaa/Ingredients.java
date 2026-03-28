/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recipediaa;

/**
 *
 * @author ranaalsubaie
 */
public class Ingredients 
{
    
private String name;
    private String quantity;
    private String measurementUnit;
    
    public Ingredients(String name, String quantity, String measurementUnit) {
        this.name = name;
        this.quantity = quantity;
        this.measurementUnit = measurementUnit;
    }
    
    public String getName() { 
        return name; 
    }
    public String getQuantity() { 
        return quantity;
    }
    public String getMeasurementUnit() { 
        return measurementUnit; 
    }
}
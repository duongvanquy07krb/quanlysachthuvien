/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shape;

/**
 *
 * @author DuongVanQuy
 */
abstract class Shape {
    protected String color;
    
    public Shape(){}
    public Shape(String color){
        this.color = color;
        
    }
    
    abstract public double  getArea();

    @Override
    public String toString() {
        return "color=" + color + ", area=" + getArea();
    }
    
    
    
    
}

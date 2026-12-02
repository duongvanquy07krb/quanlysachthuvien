

package com.mycompany.shape;

/**
 *
 * @author DuongVanQuy
 */
public class Triangle extends Shape{
    private int base;
    private int height;
   
    public Triangle (){
    super();}
    public Triangle(String color, int base, int height){
        this.color = color;
        this.base = base;
        this.height = height;
    }
    
    public  double getArea(){
        return (base*height)/2 ;
    }

    @Override
    public String toString() {
        return "Triangle{"+"color="+ super.color + ", base=" + base + ", height=" + height + '}';
    }
    
    
    
}

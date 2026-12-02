

package com.mycompany.shape;

/**
 *
 * @author DuongVanQuy
 */
public class Rectangle extends Shape {
    private int length;
    private int width;
   
    public Rectangle (){
    super();}
    public Rectangle(String color, int length, int width){
        super(color);
        this.length = length;
        this.width = width;
    }
    
    public  double getArea(){
        return length*width;
    }

    @Override
    public String toString() {
        return "Rectangle{" +"color="+ super.color+ ", length=" + length + ", width=" + width +  '}';
    }
    
   
}

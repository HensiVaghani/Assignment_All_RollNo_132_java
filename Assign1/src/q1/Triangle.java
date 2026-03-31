/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q1;

/**
 *
 * @author root
 */
public class Triangle extends shape{
    public int base,height;

    public Triangle(int base, int height, String color) {
        super(color);
        this.base = base;
        this.height = height;
    }
    
    @Override
    double getArea()
    {
        return base*height;
    }
    
    @Override
    public String toString()
    {
        return "Triangle Area = " + getArea() + " , color = " + color;
    }
}

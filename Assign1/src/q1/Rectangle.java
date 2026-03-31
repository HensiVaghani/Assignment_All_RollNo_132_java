/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q1;

/**
 *
 * @author root
 */
public class Rectangle extends shape{
    public int length,width;

    public Rectangle(int length, int width, String color) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    double getArea()
    {
        return length*width;
    }
    
    @Override
    public String toString()
    {
        return "Rectangle area = " + getArea() + " , color = " + color;
    }
}
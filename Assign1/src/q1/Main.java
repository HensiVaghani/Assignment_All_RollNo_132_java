/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package q1;
import java.util.*;

/**
 *
 * @author root
 */
public class Main {
    
    public static void main(String[] args) {
        
       shape s1 = new Rectangle(15, 20, "Purple");
       shape s2 = new Triangle(20, 20, "Green");
       
        System.out.println(s1.toString());
        System.out.println(s2.toString());
        
        Rectangle r1 = (Rectangle) s1;
        Triangle t1 = (Triangle) s2;
        
        System.out.println(r1);
        System.out.println(t1);
    
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package q3;

/**
 *
 * @author root
 */
public interface Featurable 
{
    void foreground(String color);
    void background(String color);
    void font(String f);

    String getforeground();
    String getbackground();
    String getfont();
        
}

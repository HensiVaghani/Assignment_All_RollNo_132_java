/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatefulEjbClass.java to edit this template
 */
package ejb;

import jakarta.ejb.Stateful;
import jakarta.ejb.LocalBean;
import java.util.*;
import model.Book;

/**
 *
 * @author root
 */
@Stateful
@LocalBean
public class CartBean {

    private List<Book> cart = new ArrayList<>();

    public void addToCart(Book b) {
        cart.add(b);
    }

    public List<Book> getCartItems() {
        return cart;
    }

    public double getTotal() {
        return cart.stream().mapToDouble(Book::getPrice).sum();
    }

    public void clearCart() {
        cart.clear();
    }
}

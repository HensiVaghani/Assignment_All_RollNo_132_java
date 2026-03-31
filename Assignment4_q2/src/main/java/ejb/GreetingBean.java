/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package ejb;

import jakarta.ejb.Stateless;

@Stateless
public class GreetingBean implements GreetingBeanLocal {

    public void sendMessage(String msg) {

        // Simulating 3 subscribers
        subscriber1(msg);
        subscriber2(msg);
        subscriber3(msg);
    }

    private void subscriber1(String msg) {
        System.out.println("Subscriber1 received: " + msg);
    }

    private void subscriber2(String msg) {
        System.out.println("Subscriber2 received: " + msg);
    }

    private void subscriber3(String msg) {
        System.out.println("Subscriber3 received: " + msg);
    }
}

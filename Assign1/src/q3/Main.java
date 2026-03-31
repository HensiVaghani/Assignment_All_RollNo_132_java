/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q3;
import java.util.*;
/**
 *
 * @author root
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataTable table = null;

        try {
            System.out.print("Enter rows: ");
            int r = sc.nextInt();
            System.out.print("Enter columns: ");
            int c = sc.nextInt();
            table = new DataTable(r, c);
        } catch (TableException e) {
            System.out.println(e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n1.Insert Value");
            System.out.println("2.Insert Row");
            System.out.println("3.Delete Row");
            System.out.println("4.Insert Col");
            System.out.println("5.Delete Col");
            System.out.println("6.Display Table");
            System.out.println("7.Populate HT");
            System.out.println("8.Set Font");
            System.out.println("9.Set Colors");
            System.out.println("0.Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Row/Col/Value: ");
                    table.setValue(sc.nextInt(), sc.nextInt(), sc.next());
                    break;
                case 2:
                    System.out.print("Index: ");
                    table.insertRow(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Index: ");
                    table.deleteRow(sc.nextInt());
                    break;
                case 4:
                    System.out.print("Index: ");
                    table.insertColumn(sc.nextInt());
                    break;
                case 5:
                    System.out.print("Index: ");
                    table.deleteColumn(sc.nextInt());
                    break;
                case 6:
                    table.display();
                    break;
                case 7:
                    Hashtable<Integer, String> ht = new Hashtable<>();
                    ht.put(1, "Apple"); ht.put(2, "Banana");
                    table.populateFromHashtable(ht);
                    break;
                case 8:
                    System.out.print("Enter Font Name: ");
                    table.font(sc.nextLine());
                    break;
                case 9:
                    System.out.print("Foreground Color: ");
                    table.foreground(sc.nextLine());
                    System.out.print("Background Color: ");
                    table.background(sc.nextLine());
                    break;
                case 0:
                    System.exit(0);
            }
        }
    }
}

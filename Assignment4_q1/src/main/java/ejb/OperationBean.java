/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package ejb;

import jakarta.ejb.Stateless;
import jakarta.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Stateless
public class OperationBean implements OperationBeanLocal {

    @Resource(lookup = "jdbc/bookdata")
    DataSource ds;

    public void executeOperation(String msg) {
        try {
            String[] parts = msg.split(":");

            String op = parts[0];
            String table = parts[1];

            Connection con = ds.getConnection();
            Statement st = con.createStatement();

            String query = "";

            if (op.equals("I")) {
                query = "INSERT INTO " + table + "(" + parts[2] + ") VALUES (" + parts[3] + ")";
            }
            else if (op.equals("U")) {
                query = "UPDATE " + table + " SET " + parts[2] + "=" + parts[3] + " " + parts[4];
            }
            else if (op.equals("D")) {
                query = "DELETE FROM " + table + " " + parts[4];
            }

            System.out.println("Executing: " + query);
            st.executeUpdate(query);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

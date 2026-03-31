/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q4;

/**
 *
 * @author root
 */
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CustomerApp extends JFrame {
    // UI Components
    JTextField txtName, txtHomePh, txtBusPh, txtFax, txtCell, txtPager, txtChildren, txtIncome, txtPhoto;
    JTextArea areaHomeAdd, areaBusAdd;
    JComboBox<String> comboMarital;
    
    // JDBC Variables
    Connection con;
    Statement stmt;
    ResultSet rs;

    public CustomerApp() {
        setupUI();
        connectToDB();
    }

    private void setupUI() {
        setTitle("Retail Customer Management System");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Form Panel
        JPanel pnlForm = new JPanel(new GridLayout(0, 2, 10, 5));
        pnlForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnlForm.add(new JLabel("Full Name:")); txtName = new JTextField(); pnlForm.add(txtName);
        pnlForm.add(new JLabel("Home Address:")); areaHomeAdd = new JTextArea(2, 5); pnlForm.add(new JScrollPane(areaHomeAdd));
        pnlForm.add(new JLabel("Home Phone:")); txtHomePh = new JTextField(); pnlForm.add(txtHomePh);
        pnlForm.add(new JLabel("Business Address:")); areaBusAdd = new JTextArea(2, 5); pnlForm.add(new JScrollPane(areaBusAdd));
        pnlForm.add(new JLabel("Business Phone:")); txtBusPh = new JTextField(); pnlForm.add(txtBusPh);
        pnlForm.add(new JLabel("Fax:")); txtFax = new JTextField(); pnlForm.add(txtFax);
        pnlForm.add(new JLabel("Cellular:")); txtCell = new JTextField(); pnlForm.add(txtCell);
        pnlForm.add(new JLabel("Pager:")); txtPager = new JTextField(); pnlForm.add(txtPager);
        pnlForm.add(new JLabel("Marital Status:")); 
        comboMarital = new JComboBox<>(new String[]{"Single", "Married", "Widowed", "Divorced"}); pnlForm.add(comboMarital);
        pnlForm.add(new JLabel("No. of Children:")); txtChildren = new JTextField(); pnlForm.add(txtChildren);
        pnlForm.add(new JLabel("Annual Income:")); txtIncome = new JTextField(); pnlForm.add(txtIncome);
        pnlForm.add(new JLabel("Photo Path:")); txtPhoto = new JTextField(); pnlForm.add(txtPhoto);

        JPanel pnlButtons = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Add/Save");
        JButton btnDelete = new JButton("Delete");
        JButton btnPrev = new JButton("<< Previous");
        JButton btnNext = new JButton("Next >>");
        JButton btnAvg = new JButton("Avg Salary (Married)");

        pnlButtons.add(btnPrev); pnlButtons.add(btnNext);
        pnlButtons.add(btnAdd); pnlButtons.add(btnDelete);
        pnlButtons.add(btnAvg);

        add(pnlForm, BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> saveRecord());
        btnDelete.addActionListener(e -> deleteRecord());
        btnNext.addActionListener(e -> moveNext());
        btnPrev.addActionListener(e -> movePrev());
        btnAvg.addActionListener(e -> calculateAvgSalary());
    }

   private void connectToDB() {
    try {
        String url = "jdbc:mysql://localhost:3306/retail_db?serverTimezone=UTC";
        String user = "root";
        String password = "root";

        con = DriverManager.getConnection(url, user, password);
        stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
        refreshData();
        System.out.println("Connection Successful!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Connection Failed! \nCheck if MySQL is running in XAMPP/WAMP.\nError: " + e.getMessage());
    }
}

    private void refreshData() throws SQLException {
        rs = stmt.executeQuery("SELECT * FROM customers");
        if (rs.next()) displayCurrentRecord();
    }

    private void displayCurrentRecord() throws SQLException {
        txtName.setText(rs.getString("name"));
        areaHomeAdd.setText(rs.getString("home_address"));
        txtHomePh.setText(rs.getString("home_phone"));
        areaBusAdd.setText(rs.getString("bus_address"));
        txtBusPh.setText(rs.getString("bus_phone"));
        txtFax.setText(rs.getString("fax"));
        txtCell.setText(rs.getString("cell_phone"));
        txtPager.setText(rs.getString("pager"));
        comboMarital.setSelectedItem(rs.getString("marital_status"));
        txtChildren.setText(rs.getString("no_of_children"));
        txtIncome.setText(rs.getString("annual_income"));
        txtPhoto.setText(rs.getString("photo_path"));
    }

    private void saveRecord() {
        try {
            String sql = "INSERT INTO customers (name, home_address, home_phone, bus_address, bus_phone, fax, cell_phone, pager, marital_status, no_of_children, annual_income, photo_path) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, txtName.getText());
            pstmt.setString(2, areaHomeAdd.getText());
            pstmt.setString(3, txtHomePh.getText());
            pstmt.setString(4, areaBusAdd.getText());
            pstmt.setString(5, txtBusPh.getText());
            pstmt.setString(6, txtFax.getText());
            pstmt.setString(7, txtCell.getText());
            pstmt.setString(8, txtPager.getText());
            pstmt.setString(9, comboMarital.getSelectedItem().toString());
            pstmt.setInt(10, Integer.parseInt(txtChildren.getText()));
            pstmt.setDouble(11, Double.parseDouble(txtIncome.getText()));
            pstmt.setString(12, txtPhoto.getText());
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Saved Successfully!");
            refreshData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Save Error: " + e.getMessage());
        }
    }

    private void deleteRecord() {
        try {
            rs.deleteRow();
            JOptionPane.showMessageDialog(this, "Record Deleted!");
            refreshData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Delete Error: Ensure a record is selected.");
        }
    }

    private void moveNext() {
        try { if (rs.next()) displayCurrentRecord(); } catch (Exception e) {}
    }

    private void movePrev() {
        try { if (rs.previous()) displayCurrentRecord(); } catch (Exception e) {}
    }

    private void calculateAvgSalary() {
        try {
            CallableStatement cstmt = con.prepareCall("{call GetAvgMarriedIncome(?)}");
            cstmt.registerOutParameter(1, Types.DOUBLE);
            cstmt.execute();
            double avg = cstmt.getDouble(1);
            JOptionPane.showMessageDialog(this, "Average Annual Salary of Married Customers: $" + String.format("%.2f", avg));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Procedure Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomerApp().setVisible(true));
    }
}

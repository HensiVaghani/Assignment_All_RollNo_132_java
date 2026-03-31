/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class AddressBookGUI extends JFrame {

    private ArrayList<Address> addressList = new ArrayList<>();

    private JTextField txtName, txtHomeAddress, txtPhone,
            txtBusinessAddress, txtBusinessPhone,
            txtFax, txtCell, txtPager, txtSearch;

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch;

    public AddressBookGUI() {

        setTitle("Address Book");
        setSize(1050, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 20));

        searchPanel.add(new JLabel("Search Name:"));
        txtSearch = new JTextField(15);
        searchPanel.add(txtSearch);

        btnSearch = new JButton("Search");
        searchPanel.add(btnSearch);

        add(searchPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(9, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder(""));

        txtName = new JTextField();
        txtHomeAddress = new JTextField();
        txtPhone = new JTextField();
        txtBusinessAddress = new JTextField();
        txtBusinessPhone = new JTextField();
        txtFax = new JTextField();
        txtCell = new JTextField();
        txtPager = new JTextField();

        formPanel.add(new JLabel("Name")); formPanel.add(txtName);
        formPanel.add(new JLabel("Home Address")); formPanel.add(txtHomeAddress);
        formPanel.add(new JLabel("Home Phone")); formPanel.add(txtPhone);
        formPanel.add(new JLabel("Business Address")); formPanel.add(txtBusinessAddress);
        formPanel.add(new JLabel("Business Phone")); formPanel.add(txtBusinessPhone);
        formPanel.add(new JLabel("Fax Number")); formPanel.add(txtFax);
        formPanel.add(new JLabel("Cell Phone")); formPanel.add(txtCell);
        formPanel.add(new JLabel("Pager Number")); formPanel.add(txtPager);

        add(formPanel, BorderLayout.WEST);

        String[] columns = {
                "Name", "Home Address", "Home Phone",
                "Business Address", "Business Phone",
                "Fax", "Cell", "Pager"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY, 2),
                ""
        ));

        add(tableScroll, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addRecord());
        btnUpdate.addActionListener(e -> updateRecord());
        btnDelete.addActionListener(e -> deleteRecord());
        btnClear.addActionListener(e -> clearFields());
        btnSearch.addActionListener(e -> searchRecord());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                loadFromTable(table.getSelectedRow());
            }
        });

        setVisible(true);
    }

    private void addRecord() {
        Address a = new Address(
                txtName.getText(),
                txtHomeAddress.getText(),
                txtPhone.getText(),
                txtBusinessAddress.getText(),
                txtBusinessPhone.getText(),
                Integer.parseInt(txtFax.getText()),
                Integer.parseInt(txtCell.getText()),
                Integer.parseInt(txtPager.getText())
        );

        addressList.add(a);

        model.addRow(new Object[]{
                a.getName(), a.getHomeAddress(), a.getPhoneNumber(),
                a.getBusinessAddress(), a.getBPhoneNumber(),
                a.getfaxNumber(), a.getCellPhone(), a.getPagerNumber()
        });

        clearFields();
    }

    private void updateRecord() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Address a = addressList.get(row);

        a.setName(txtName.getText());
        a.setHomeAddress(txtHomeAddress.getText());
        a.setPhoneNumber(txtPhone.getText());
        a.setBusinessAddress(txtBusinessAddress.getText());
        a.setBPhoneNumber(txtBusinessPhone.getText());
        a.setfaxNumber(Integer.parseInt(txtFax.getText()));
        a.setCellPhone(Integer.parseInt(txtCell.getText()));
        a.setPagerNumber(Integer.parseInt(txtPager.getText()));

        for (int i = 0; i < 8; i++)
            model.setValueAt(
                    new Object[]{a.getName(), a.getHomeAddress(), a.getPhoneNumber(),
                            a.getBusinessAddress(), a.getBPhoneNumber(),
                            a.getfaxNumber(), a.getCellPhone(), a.getPagerNumber()}[i],
                    row, i
            );
    }

    private void deleteRecord() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        addressList.remove(row);
        model.removeRow(row);
        clearFields();
    }

    private void searchRecord() {
        String name = txtSearch.getText().trim();

        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equalsIgnoreCase(name)) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                loadFromTable(i);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Record not found");
    }

    private void loadFromTable(int row) {
        if (row == -1) return;

        txtName.setText(model.getValueAt(row, 0).toString());
        txtHomeAddress.setText(model.getValueAt(row, 1).toString());
        txtPhone.setText(model.getValueAt(row, 2).toString());
        txtBusinessAddress.setText(model.getValueAt(row, 3).toString());
        txtBusinessPhone.setText(model.getValueAt(row, 4).toString());
        txtFax.setText(model.getValueAt(row, 5).toString());
        txtCell.setText(model.getValueAt(row, 6).toString());
        txtPager.setText(model.getValueAt(row, 7).toString());
    }

    private void clearFields() {
        txtName.setText("");
        txtHomeAddress.setText("");
        txtPhone.setText("");
        txtBusinessAddress.setText("");
        txtBusinessPhone.setText("");
        txtFax.setText("");
        txtCell.setText("");
        txtPager.setText("");
        txtSearch.setText("");
        table.clearSelection();
    }

    public static void main(String[] args) {
        new AddressBookGUI();
    }
}




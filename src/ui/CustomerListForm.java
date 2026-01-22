package ui;

import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CustomerListForm {

    JFrame frame;
    JTable table;
    DefaultTableModel model;

    public CustomerListForm() {

        frame = new JFrame("Customer List");
        frame.setSize(700, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // ================= TABLE =================
        model = new DefaultTableModel(
                new String[]{"ID", "Name", "PhoneNo", "Address"}, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false; // disable inline edit
            }
        };

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        // ================= BUTTONS =================
        JButton btnAdd = new JButton("Add Customer");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topPanel.add(btnAdd);
        topPanel.add(btnEdit);
        topPanel.add(btnDelete);

        // ================= ADD TO FRAME =================
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(sp, BorderLayout.CENTER);

        // ================= LOAD DATA =================
        loadData();

        // ================= BUTTON ACTIONS =================

        // ADD
        btnAdd.addActionListener(e -> {
            new CustomerForm(this); // open insert form
        });

        // EDIT
        btnEdit.addActionListener(e -> editCustomer());

        // DELETE
        btnDelete.addActionListener(e -> deleteCustomer());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ================= METHODS =================

    public void loadData() {
        model.setRowCount(0);
        List<Customer> list = new CustomerDAO().getAll();

        for (Customer c : list) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getName(),
                    c.getPhoneNo(),
                    c.getAddress()
            });
        }
    }

    void deleteCustomer() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Please select a row");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to delete?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            new CustomerDAO().delete(id);
            loadData();
        }
    }

    void editCustomer() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Select a row to edit");
            return;
        }

        Customer c = new Customer();
        c.setId((int) model.getValueAt(row, 0));
        c.setName(model.getValueAt(row, 1).toString());
        c.setPhoneNo(model.getValueAt(row, 2).toString());
        c.setAddress(model.getValueAt(row, 3).toString());

        new CustomerEditForm(c, this);
    }
}
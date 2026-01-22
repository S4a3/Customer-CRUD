package ui;
import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;
public class CustomerForm {
    JFrame frame;
    JTextField txtName, txtPhoneNo, txtAddress;
    CustomerListForm listForm;

    public CustomerForm(CustomerListForm listForm) {
        this.listForm = listForm;

        frame = new JFrame("Add Customer");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(40, 40, 100, 25);
        frame.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(120, 40, 200, 25);
        frame.add(txtName);

        JLabel lblPhoneNo = new JLabel("Phone No.");
        lblPhoneNo.setBounds(40, 80, 100, 25);
        frame.add(lblPhoneNo);

        txtPhoneNo = new JTextField();
        txtPhoneNo.setBounds(120, 80, 200, 25);
        frame.add(txtPhoneNo);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(40, 120, 100, 25);
        frame.add(lblAddress);

        txtAddress = new JTextField();
        txtAddress.setBounds(120, 120, 200, 25);
        frame.add(txtAddress);

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(140, 170, 100, 30);
        frame.add(btnSave);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(250, 170, 100, 30);
        frame.add(btnClear);

        btnSave.addActionListener(e -> {
            Customer cus = new Customer();
            cus.setName(txtName.getText());
            cus.setPhoneNo(txtPhoneNo.getText());
            cus.setAddress(txtAddress.getText());

            new CustomerDAO().insert(cus);

            JOptionPane.showMessageDialog(frame, "Customer Saved");

            listForm.loadData(); // REFRESH GRID
            frame.dispose();     // close form
        });

        btnClear.addActionListener(e -> {
            txtName.setText("");
            txtPhoneNo.setText("");
            txtAddress.setText("");
        });

        frame.setVisible(true);
    }

    // keep main only for testing
    public static void main(String[] args) {
        new CustomerForm(null);
    }
}


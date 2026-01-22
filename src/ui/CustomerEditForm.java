package ui;

import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;

public class CustomerEditForm {

    public CustomerEditForm(Customer cus, CustomerListForm listForm) {

        JFrame frame = new JFrame("Edit Customer");
        frame.setSize(350, 250);
        frame.setLayout(null);

        JTextField txtName = new JTextField(cus.getName());
        JTextField txtPhoneNo = new JTextField(cus.getPhoneNo());
        JTextField txtAddress = new JTextField(cus.getAddress());

        txtName.setBounds(100, 30, 200, 25);
        txtPhoneNo.setBounds(100, 70, 200, 25);
        txtAddress.setBounds(100, 110, 200, 25);

        frame.add(new JLabel("Name")).setBounds(30, 30, 70, 25);
        frame.add(new JLabel("PhoneNo")).setBounds(30, 70, 70, 25);
        frame.add(new JLabel("Address")).setBounds(30, 110, 70, 25);

        frame.add(txtName);
        frame.add(txtPhoneNo);
        frame.add(txtAddress);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(120, 160, 100, 30);
        frame.add(btnUpdate);

        btnUpdate.addActionListener(e -> {
            cus.setName(txtName.getText());
            cus.setPhoneNo(txtPhoneNo.getText());
            cus.setAddress(txtAddress.getText());

            new CustomerDAO().update(cus);
            listForm.loadData();
            frame.dispose();
        });

        frame.setVisible(true);
    }
}
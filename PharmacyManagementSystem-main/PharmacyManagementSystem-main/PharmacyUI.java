package com.pharmacy.ui;

import javax.swing.*;
import java.awt.event.*;
import com.pharmacy.dao.MedicineDAO;
import com.pharmacy.model.Medicine;

public class PharmacyUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Pharmacy Management System");
        frame.setSize(400, 400);
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 100, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(120, 20, 200, 25);
        frame.add(nameField);

        JLabel batchLabel = new JLabel("Batch:");
        batchLabel.setBounds(20, 60, 100, 25);
        frame.add(batchLabel);

        JTextField batchField = new JTextField();
        batchField.setBounds(120, 60, 200, 25);
        frame.add(batchField);

        JLabel expiryLabel = new JLabel("Expiry:");
        expiryLabel.setBounds(20, 100, 100, 25);
        frame.add(expiryLabel);

        JTextField expiryField = new JTextField();
        expiryField.setBounds(120, 100, 200, 25);
        frame.add(expiryField);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(20, 140, 100, 25);
        frame.add(priceLabel);

        JTextField priceField = new JTextField();
        priceField.setBounds(120, 140, 200, 25);
        frame.add(priceField);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(20, 180, 100, 25);
        frame.add(qtyLabel);

        JTextField qtyField = new JTextField();
        qtyField.setBounds(120, 180, 200, 25);
        frame.add(qtyField);

        JButton addBtn = new JButton("Add Medicine");
        addBtn.setBounds(120, 230, 150, 30);
        frame.add(addBtn);

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Medicine med = new Medicine(
                    nameField.getText(),
                    batchField.getText(),
                    expiryField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(qtyField.getText())
                );

                new MedicineDAO().addMedicine(med);
                JOptionPane.showMessageDialog(frame, "Medicine Added!");
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

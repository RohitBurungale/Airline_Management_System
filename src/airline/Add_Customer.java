package airline;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Add_Customer extends JFrame implements ActionListener {
    
    JTextField nameField, nationalityField, passportField, addressField, phoneField, aadharField;
    JButton saveButton, cancelButton;
    
    public Add_Customer() {
        // Window setup
        setTitle("Add Customer Details");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        // Title
        JLabel title = new JLabel("ADD CUSTOMER DETAILS");
        title.setBounds(150, 20, 400, 35);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(0, 102, 204));
        add(title);
        
        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 150, 25);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(nameLabel);
        
        nameField = new JTextField();
        nameField.setBounds(250, 80, 300, 25);
        add(nameField);
        
        // Nationality
        JLabel nationalityLabel = new JLabel("Nationality:");
        nationalityLabel.setBounds(50, 130, 150, 25);
        nationalityLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(nationalityLabel);
        
        nationalityField = new JTextField();
        nationalityField.setBounds(250, 130, 300, 25);
        add(nationalityField);
        
        // Passport Number
        JLabel passportLabel = new JLabel("Passport Number:");
        passportLabel.setBounds(50, 180, 150, 25);
        passportLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(passportLabel);
        
        passportField = new JTextField();
        passportField.setBounds(250, 180, 300, 25);
        add(passportField);
        
        // Address
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 230, 150, 25);
        addressLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(addressLabel);
        
        addressField = new JTextField();
        addressField.setBounds(250, 230, 300, 25);
        add(addressField);
        
        // Phone
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(50, 280, 150, 25);
        phoneLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(phoneLabel);
        
        phoneField = new JTextField();
        phoneField.setBounds(250, 280, 300, 25);
        add(phoneField);
        
        // Aadhar/National ID
        JLabel aadharLabel = new JLabel("National ID:");
        aadharLabel.setBounds(50, 330, 150, 25);
        aadharLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(aadharLabel);
        
        aadharField = new JTextField();
        aadharField.setBounds(250, 330, 300, 25);
        add(aadharField);
        
        // Save Button
        saveButton = new JButton("Save Customer");
        saveButton.setBounds(150, 400, 150, 35);
        saveButton.setBackground(new Color(34, 139, 34));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.addActionListener(this);
        add(saveButton);
        
        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(320, 400, 150, 35);
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.addActionListener(this);
        add(cancelButton);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveButton) {
            String name = nameField.getText();
            String nationality = nationalityField.getText();
            String passport = passportField.getText();
            String address = addressField.getText();
            String phone = phoneField.getText();
            String nationalId = aadharField.getText();
            
            // Validation
            if (name.equals("") || passport.equals("") || phone.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all required fields!");
                return;
            }
            
            try {
                Conn conn = new Conn();
                
                String query = "INSERT INTO customer (name, nationality, passport_number, address, phone, national_id) " +
                              "VALUES ('" + name + "', '" + nationality + "', '" + passport + "', '" + 
                              address + "', '" + phone + "', '" + nationalId + "')";
                
                conn.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Customer Added Successfully!");
                
                // Clear fields
                nameField.setText("");
                nationalityField.setText("");
                passportField.setText("");
                addressField.setText("");
                phoneField.setText("");
                aadharField.setText("");
                
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
            
        } else if (e.getSource() == cancelButton) {
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new Add_Customer();
    }
}
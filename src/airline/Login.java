package airline;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton, resetButton;
    
    public Login() {
        setTitle("Airline Management System - Login");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel title = new JLabel("LOGIN");
        title.setBounds(180, 20, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(0, 102, 204));
        add(title);
        
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 80, 100, 25);
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(usernameLabel);
        
        usernameField = new JTextField();
        usernameField.setBounds(150, 80, 250, 25);
        add(usernameField);
        
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 120, 100, 25);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(passwordLabel);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 120, 250, 25);
        add(passwordField);
        
        loginButton = new JButton("Login");
        loginButton.setBounds(100, 180, 100, 30);
        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this);
        add(loginButton);
        
        resetButton = new JButton("Reset");
        resetButton.setBounds(220, 180, 100, 30);
        resetButton.setBackground(new Color(255, 102, 0));
        resetButton.setForeground(Color.WHITE);
        resetButton.addActionListener(this);
        add(resetButton);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            
            try {
                Conn conn = new Conn();
                String query = "SELECT * FROM login WHERE username='" + username + 
                              "' AND password='" + password + "'";
                ResultSet rs = conn.s.executeQuery(query);
                
                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    setVisible(false);
                    new Mainframe();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password!");
                }
                
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        } else if (e.getSource() == resetButton) {
            usernameField.setText("");
            passwordField.setText("");
        }
    }
}
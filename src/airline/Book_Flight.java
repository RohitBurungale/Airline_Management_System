package airline;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;

public class Book_Flight extends JFrame implements ActionListener {
    
    JComboBox<String> customerCombo, flightCombo;
    JTextField seatField, pnrField, dateField;
    JButton bookButton, cancelButton, fetchCustomerButton, fetchFlightButton;
    JLabel customerNameLabel, flightDetailsLabel;
    
    public Book_Flight() {
        setTitle("Book Flight");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        // Title
        JLabel title = new JLabel("BOOK FLIGHT");
        title.setBounds(250, 20, 300, 35);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 102, 204));
        add(title);
        
        // PNR Number (Auto-generated)
        JLabel pnrLabel = new JLabel("PNR Number:");
        pnrLabel.setBounds(50, 80, 150, 25);
        pnrLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(pnrLabel);
        
        pnrField = new JTextField();
        pnrField.setBounds(250, 80, 300, 25);
        pnrField.setEditable(false);
        pnrField.setBackground(Color.LIGHT_GRAY);
        pnrField.setText(generatePNR());
        add(pnrField);
        
        // Customer ID
        JLabel customerLabel = new JLabel("Select Customer:");
        customerLabel.setBounds(50, 130, 150, 25);
        customerLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(customerLabel);
        
        customerCombo = new JComboBox<>();
        customerCombo.setBounds(250, 130, 300, 25);
        add(customerCombo);
        
        fetchCustomerButton = new JButton("Load Customers");
        fetchCustomerButton.setBounds(560, 130, 120, 25);
        fetchCustomerButton.setBackground(new Color(0, 102, 204));
        fetchCustomerButton.setForeground(Color.WHITE);
        fetchCustomerButton.setFont(new Font("Arial", Font.PLAIN, 12));
        fetchCustomerButton.addActionListener(this);
        add(fetchCustomerButton);
        
        // Customer Name Display
        customerNameLabel = new JLabel("");
        customerNameLabel.setBounds(250, 160, 400, 25);
        customerNameLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        customerNameLabel.setForeground(new Color(0, 150, 0));
        add(customerNameLabel);
        
        // Flight Code
        JLabel flightLabel = new JLabel("Select Flight:");
        flightLabel.setBounds(50, 200, 150, 25);
        flightLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(flightLabel);
        
        flightCombo = new JComboBox<>();
        flightCombo.setBounds(250, 200, 300, 25);
        add(flightCombo);
        
        fetchFlightButton = new JButton("Load Flights");
        fetchFlightButton.setBounds(560, 200, 120, 25);
        fetchFlightButton.setBackground(new Color(0, 102, 204));
        fetchFlightButton.setForeground(Color.WHITE);
        fetchFlightButton.setFont(new Font("Arial", Font.PLAIN, 12));
        fetchFlightButton.addActionListener(this);
        add(fetchFlightButton);
        
        // Flight Details Display
        flightDetailsLabel = new JLabel("");
        flightDetailsLabel.setBounds(250, 230, 400, 25);
        flightDetailsLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        flightDetailsLabel.setForeground(new Color(0, 150, 0));
        add(flightDetailsLabel);
        
        // Seat Number
        JLabel seatLabel = new JLabel("Seat Number:");
        seatLabel.setBounds(50, 270, 150, 25);
        seatLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(seatLabel);
        
        seatField = new JTextField();
        seatField.setBounds(250, 270, 300, 25);
        add(seatField);
        
        JLabel seatHint = new JLabel("(e.g., A1, B12, C5)");
        seatHint.setBounds(250, 295, 200, 20);
        seatHint.setFont(new Font("Arial", Font.ITALIC, 12));
        seatHint.setForeground(Color.GRAY);
        add(seatHint);
        
        // Journey Date
        JLabel dateLabel = new JLabel("Journey Date:");
        dateLabel.setBounds(50, 330, 150, 25);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(dateLabel);
        
        dateField = new JTextField();
        dateField.setBounds(250, 330, 300, 25);
        add(dateField);
        
        JLabel dateHint = new JLabel("(Format: YYYY-MM-DD, e.g., 2025-01-20)");
        dateHint.setBounds(250, 355, 300, 20);
        dateHint.setFont(new Font("Arial", Font.ITALIC, 12));
        dateHint.setForeground(Color.GRAY);
        add(dateHint);
        
        // Book Button
        bookButton = new JButton("Book Flight");
        bookButton.setBounds(200, 450, 150, 40);
        bookButton.setBackground(new Color(34, 139, 34));
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Arial", Font.BOLD, 16));
        bookButton.addActionListener(this);
        add(bookButton);
        
        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(370, 450, 150, 40);
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 16));
        cancelButton.addActionListener(this);
        add(cancelButton);
        
        // Information Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setBounds(50, 510, 600, 40);
        infoPanel.setBackground(new Color(230, 240, 255));
        infoPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        
        JLabel infoLabel = new JLabel("💡 Tip: Load customers and flights first, then fill the form");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        infoLabel.setForeground(new Color(0, 102, 204));
        infoPanel.add(infoLabel);
        add(infoPanel);
        
        setVisible(true);
    }
    
    private String generatePNR() {
        Random random = new Random();
        return "PNR" + (random.nextInt(900000) + 100000);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == fetchCustomerButton) {
            loadCustomers();
        } else if (e.getSource() == fetchFlightButton) {
            loadFlights();
        } else if (e.getSource() == bookButton) {
            bookFlight();
        } else if (e.getSource() == cancelButton) {
            dispose();
        }
    }
    
    private void loadCustomers() {
        customerCombo.removeAllItems();
        try {
            Conn conn = new Conn();
            String query = "SELECT customer_id, name, passport_number FROM customer";
            ResultSet rs = conn.s.executeQuery(query);
            
            int count = 0;
            while (rs.next()) {
                String customerId = rs.getString("customer_id");
                String name = rs.getString("name");
                String passport = rs.getString("passport_number");
                customerCombo.addItem(customerId + " - " + name + " (" + passport + ")");
                count++;
            }
            
            if (count == 0) {
                JOptionPane.showMessageDialog(this, 
                    "No customers found!\nPlease add customers first.",
                    "No Data", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    count + " customers loaded successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading customers: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadFlights() {
        flightCombo.removeAllItems();
        try {
            Conn conn = new Conn();
            String query = "SELECT flight_code, flight_name, source, destination, price FROM flight";
            ResultSet rs = conn.s.executeQuery(query);
            
            int count = 0;
            while (rs.next()) {
                String code = rs.getString("flight_code");
                String name = rs.getString("flight_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                String price = rs.getString("price");
                flightCombo.addItem(code + " - " + name + " (" + source + " → " + destination + ") ₹" + price);
                count++;
            }
            
            if (count == 0) {
                JOptionPane.showMessageDialog(this, 
                    "No flights found!\nPlease add flights first.",
                    "No Data", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    count + " flights loaded successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading flights: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void bookFlight() {
        // Validation
        if (customerCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a customer!");
            return;
        }
        
        if (flightCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a flight!");
            return;
        }
        
        String seat = seatField.getText().trim();
        if (seat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter seat number!");
            return;
        }
        
        String date = dateField.getText().trim();
        if (date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter journey date!");
            return;
        }
        
        try {
            // Extract customer ID and flight code
            String customerStr = customerCombo.getSelectedItem().toString();
            String customerId = customerStr.split(" - ")[0];
            
            String flightStr = flightCombo.getSelectedItem().toString();
            String flightCode = flightStr.split(" - ")[0];
            
            String pnr = pnrField.getText();
            String bookingDate = java.time.LocalDate.now().toString();
            
            Conn conn = new Conn();
            String query = "INSERT INTO reservation (pnr_number, customer_id, flight_code, seat_number, booking_date, journey_date, status) " +
                          "VALUES ('" + pnr + "', " + customerId + ", '" + flightCode + "', '" + seat + "', '" + 
                          bookingDate + "', '" + date + "', 'CONFIRMED')";
            
            conn.s.executeUpdate(query);
            
            JOptionPane.showMessageDialog(this, 
                "✅ Flight Booked Successfully!\n\n" +
                "PNR Number: " + pnr + "\n" +
                "Customer ID: " + customerId + "\n" +
                "Flight: " + flightCode + "\n" +
                "Seat: " + seat + "\n" +
                "Journey Date: " + date + "\n\n" +
                "Please save your PNR number!",
                "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
            
            // Clear form and generate new PNR
            pnrField.setText(generatePNR());
            seatField.setText("");
            dateField.setText("");
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error booking flight: " + ex.getMessage(),
                "Booking Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        new Book_Flight();
    }
}
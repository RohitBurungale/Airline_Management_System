package airline;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Cancel extends JFrame implements ActionListener {
    
    JTextField pnrField;
    JButton fetchButton, cancelButton, closeButton;
    JLabel nameLabel, flightLabel, dateLabel, statusLabel, seatLabel;
    JPanel detailsPanel;
    String currentPNR = null;
    
    public Cancel() {
        setTitle("Cancel Ticket");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        // Title
        JLabel title = new JLabel("CANCEL TICKET");
        title.setBounds(230, 20, 300, 35);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(220, 20, 60));
        add(title);
        
        // PNR Input
        JLabel pnrLabel = new JLabel("Enter PNR Number:");
        pnrLabel.setBounds(50, 80, 180, 25);
        pnrLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(pnrLabel);
        
        pnrField = new JTextField();
        pnrField.setBounds(250, 80, 250, 30);
        pnrField.setFont(new Font("Arial", Font.PLAIN, 14));
        add(pnrField);
        
        fetchButton = new JButton("Fetch Details");
        fetchButton.setBounds(520, 80, 130, 30);
        fetchButton.setBackground(new Color(0, 102, 204));
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setFont(new Font("Arial", Font.BOLD, 13));
        fetchButton.addActionListener(this);
        add(fetchButton);
        
        // Details Panel
        detailsPanel = new JPanel();
        detailsPanel.setBounds(50, 140, 600, 300);
        detailsPanel.setBackground(new Color(240, 248, 255));
        detailsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
            "Booking Details",
            0, 0,
            new Font("Arial", Font.BOLD, 16),
            new Color(0, 102, 204)
        ));
        detailsPanel.setLayout(null);
        detailsPanel.setVisible(false);
        add(detailsPanel);
        
        // Detail Labels inside panel
        JLabel nameTitle = new JLabel("Customer Name:");
        nameTitle.setBounds(30, 40, 150, 25);
        nameTitle.setFont(new Font("Arial", Font.BOLD, 14));
        detailsPanel.add(nameTitle);
        
        nameLabel = new JLabel("-");
        nameLabel.setBounds(200, 40, 350, 25);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        detailsPanel.add(nameLabel);
        
        JLabel flightTitle = new JLabel("Flight Details:");
        flightTitle.setBounds(30, 80, 150, 25);
        flightTitle.setFont(new Font("Arial", Font.BOLD, 14));
        detailsPanel.add(flightTitle);
        
        flightLabel = new JLabel("-");
        flightLabel.setBounds(200, 80, 350, 25);
        flightLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        detailsPanel.add(flightLabel);
        
        JLabel seatTitle = new JLabel("Seat Number:");
        seatTitle.setBounds(30, 120, 150, 25);
        seatTitle.setFont(new Font("Arial", Font.BOLD, 14));
        detailsPanel.add(seatTitle);
        
        seatLabel = new JLabel("-");
        seatLabel.setBounds(200, 120, 350, 25);
        seatLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        detailsPanel.add(seatLabel);
        
        JLabel dateTitle = new JLabel("Journey Date:");
        dateTitle.setBounds(30, 160, 150, 25);
        dateTitle.setFont(new Font("Arial", Font.BOLD, 14));
        detailsPanel.add(dateTitle);
        
        dateLabel = new JLabel("-");
        dateLabel.setBounds(200, 160, 350, 25);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        detailsPanel.add(dateLabel);
        
        JLabel statusTitle = new JLabel("Status:");
        statusTitle.setBounds(30, 200, 150, 25);
        statusTitle.setFont(new Font("Arial", Font.BOLD, 14));
        detailsPanel.add(statusTitle);
        
        statusLabel = new JLabel("-");
        statusLabel.setBounds(200, 200, 350, 25);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        detailsPanel.add(statusLabel);
        
        // Warning Label
        JLabel warningLabel = new JLabel("⚠️ This action cannot be undone!");
        warningLabel.setBounds(150, 250, 300, 25);
        warningLabel.setFont(new Font("Arial", Font.ITALIC, 13));
        warningLabel.setForeground(new Color(220, 20, 60));
        detailsPanel.add(warningLabel);
        
        // Cancel Ticket Button
        cancelButton = new JButton("Cancel This Ticket");
        cancelButton.setBounds(200, 470, 170, 40);
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 15));
        cancelButton.addActionListener(this);
        cancelButton.setVisible(false);
        add(cancelButton);
        
        // Close Button
        closeButton = new JButton("Close");
        closeButton.setBounds(390, 470, 130, 40);
        closeButton.setBackground(new Color(128, 128, 128));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(new Font("Arial", Font.BOLD, 15));
        closeButton.addActionListener(this);
        add(closeButton);
        
        // Info Label
        JLabel infoLabel = new JLabel("💡 Tip: Enter PNR number and click 'Fetch Details' to view booking");
        infoLabel.setBounds(120, 520, 500, 30);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(100, 100, 100));
        add(infoLabel);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == fetchButton) {
            fetchBookingDetails();
        } else if (e.getSource() == cancelButton) {
            cancelTicket();
        } else if (e.getSource() == closeButton) {
            dispose();
        }
    }
    
    private void fetchBookingDetails() {
        String pnr = pnrField.getText().trim();
        
        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter PNR number!",
                "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Conn conn = new Conn();
            
            String query = "SELECT r.pnr_number, c.name, c.passport_number, " +
                          "f.flight_code, f.flight_name, f.source, f.destination, " +
                          "r.seat_number, r.journey_date, r.status " +
                          "FROM reservation r " +
                          "JOIN customer c ON r.customer_id = c.customer_id " +
                          "JOIN flight f ON r.flight_code = f.flight_code " +
                          "WHERE r.pnr_number = '" + pnr + "'";
            
            ResultSet rs = conn.s.executeQuery(query);
            
            if (rs.next()) {
                currentPNR = rs.getString("pnr_number");
                String customerName = rs.getString("name");
                String passport = rs.getString("passport_number");
                String flightCode = rs.getString("flight_code");
                String flightName = rs.getString("flight_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                String seat = rs.getString("seat_number");
                String journeyDate = rs.getString("journey_date");
                String status = rs.getString("status");
                
                // Check if already cancelled
                if (status.equals("CANCELLED")) {
                    JOptionPane.showMessageDialog(this,
                        "This ticket is already cancelled!",
                        "Already Cancelled", JOptionPane.WARNING_MESSAGE);
                    detailsPanel.setVisible(false);
                    cancelButton.setVisible(false);
                    return;
                }
                
                // Update labels
                nameLabel.setText(customerName + " (Passport: " + passport + ")");
                flightLabel.setText(flightCode + " - " + flightName + " (" + source + " → " + destination + ")");
                seatLabel.setText(seat);
                dateLabel.setText(journeyDate);
                statusLabel.setText(status);
                statusLabel.setForeground(new Color(34, 139, 34));
                
                // Show details and cancel button
                detailsPanel.setVisible(true);
                cancelButton.setVisible(true);
                
                JOptionPane.showMessageDialog(this,
                    "Booking details loaded successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } else {
                JOptionPane.showMessageDialog(this,
                    "No booking found with PNR: " + pnr + "\n\nPlease check the PNR number and try again.",
                    "Not Found", JOptionPane.ERROR_MESSAGE);
                detailsPanel.setVisible(false);
                cancelButton.setVisible(false);
                currentPNR = null;
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Error fetching booking: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void cancelTicket() {
        if (currentPNR == null) {
            JOptionPane.showMessageDialog(this,
                "Please fetch booking details first!",
                "No Booking Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Confirmation dialog
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to cancel this ticket?\n\n" +
            "PNR: " + currentPNR + "\n" +
            "Customer: " + nameLabel.getText() + "\n\n" +
            "This action cannot be undone!",
            "Confirm Cancellation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Conn conn = new Conn();
                
                // Update reservation status to CANCELLED
                String updateQuery = "UPDATE reservation SET status = 'CANCELLED' " +
                                    "WHERE pnr_number = '" + currentPNR + "'";
                conn.s.executeUpdate(updateQuery);
                
                // Also add to cancelled table (optional - for record keeping)
                String insertQuery = "INSERT INTO cancelled (pnr_number, customer_name, flight_code, " +
                                    "cancellation_date, refund_amount) " +
                                    "SELECT r.pnr_number, c.name, r.flight_code, CURDATE(), f.price * 0.8 " +
                                    "FROM reservation r " +
                                    "JOIN customer c ON r.customer_id = c.customer_id " +
                                    "JOIN flight f ON r.flight_code = f.flight_code " +
                                    "WHERE r.pnr_number = '" + currentPNR + "'";
                
                try {
                    conn.s.executeUpdate(insertQuery);
                } catch (Exception e) {
                    // If cancelled table doesn't exist, just skip it
                    System.out.println("Cancelled table might not exist: " + e.getMessage());
                }
                
                JOptionPane.showMessageDialog(this,
                    "✅ Ticket Cancelled Successfully!\n\n" +
                    "PNR: " + currentPNR + "\n" +
                    "Refund Amount: 80% of ticket price\n" +
                    "Refund will be processed in 5-7 business days.",
                    "Cancellation Successful",
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Update status label
                statusLabel.setText("CANCELLED");
                statusLabel.setForeground(new Color(220, 20, 60));
                
                // Hide cancel button
                cancelButton.setVisible(false);
                
                // Clear for next search
                currentPNR = null;
                pnrField.setText("");
                
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                    "Error cancelling ticket: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public static void main(String[] args) {
        new Cancel();
    }
}
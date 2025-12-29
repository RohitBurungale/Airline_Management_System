package airline;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Payment_Details extends JFrame implements ActionListener {
    
    JTable table;
    DefaultTableModel model;
    JButton refreshButton, closeButton;
    JLabel totalAmountLabel, totalBookingsLabel;
    
    public Payment_Details() {
        setTitle("Payment Details");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        // Title
        JLabel title = new JLabel("PAYMENT DETAILS");
        title.setBounds(400, 20, 400, 35);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 102, 204));
        add(title);
        
        // Summary Panel
        JPanel summaryPanel = new JPanel();
        summaryPanel.setBounds(30, 70, 1040, 80);
        summaryPanel.setBackground(new Color(240, 248, 255));
        summaryPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
        summaryPanel.setLayout(null);
        add(summaryPanel);
        
        JLabel summaryTitle = new JLabel("Payment Summary");
        summaryTitle.setBounds(20, 10, 200, 25);
        summaryTitle.setFont(new Font("Arial", Font.BOLD, 16));
        summaryTitle.setForeground(new Color(0, 102, 204));
        summaryPanel.add(summaryTitle);
        
        totalBookingsLabel = new JLabel("Total Bookings: 0");
        totalBookingsLabel.setBounds(40, 40, 250, 25);
        totalBookingsLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        summaryPanel.add(totalBookingsLabel);
        
        totalAmountLabel = new JLabel("Total Revenue: ₹0.00");
        totalAmountLabel.setBounds(350, 40, 300, 25);
        totalAmountLabel.setFont(new Font("Arial", Font.BOLD, 15));
        totalAmountLabel.setForeground(new Color(34, 139, 34));
        summaryPanel.add(totalAmountLabel);
        
        // Create table
        String[] columns = {"PNR Number", "Customer Name", "Passport", "Flight Code", 
                           "Flight Name", "Source → Destination", "Seat", "Journey Date", 
                           "Price", "Status"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        
        // Table styling
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(184, 207, 229));
        
        // Adjust column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(100); // PNR
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // Customer
        table.getColumnModel().getColumn(2).setPreferredWidth(100); // Passport
        table.getColumnModel().getColumn(3).setPreferredWidth(80);  // Flight Code
        table.getColumnModel().getColumn(4).setPreferredWidth(120); // Flight Name
        table.getColumnModel().getColumn(5).setPreferredWidth(150); // Route
        table.getColumnModel().getColumn(6).setPreferredWidth(60);  // Seat
        table.getColumnModel().getColumn(7).setPreferredWidth(100); // Date
        table.getColumnModel().getColumn(8).setPreferredWidth(80);  // Price
        table.getColumnModel().getColumn(9).setPreferredWidth(90);  // Status
        
        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 170, 1040, 430);
        add(scrollPane);
        
        // Refresh Button
        refreshButton = new JButton("Refresh");
        refreshButton.setBounds(420, 620, 120, 35);
        refreshButton.setBackground(new Color(0, 102, 204));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.addActionListener(this);
        add(refreshButton);
        
        // Close Button
        closeButton = new JButton("Close");
        closeButton.setBounds(560, 620, 120, 35);
        closeButton.setBackground(new Color(220, 20, 60));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.addActionListener(this);
        add(closeButton);
        
        // Load data initially
        loadPaymentDetails();
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == refreshButton) {
            loadPaymentDetails();
        } else if (e.getSource() == closeButton) {
            dispose();
        }
    }
    
    private void loadPaymentDetails() {
        // Clear existing data
        model.setRowCount(0);
        
        try {
            Conn conn = new Conn();
            
            String query = "SELECT r.pnr_number, c.name, c.passport_number, " +
                          "f.flight_code, f.flight_name, f.source, f.destination, " +
                          "r.seat_number, r.journey_date, f.price, r.status " +
                          "FROM reservation r " +
                          "JOIN customer c ON r.customer_id = c.customer_id " +
                          "JOIN flight f ON r.flight_code = f.flight_code " +
                          "ORDER BY r.booking_date DESC";
            
            ResultSet rs = conn.s.executeQuery(query);
            
            int count = 0;
            double totalRevenue = 0.0;
            
            while (rs.next()) {
                String pnr = rs.getString("pnr_number");
                String customerName = rs.getString("name");
                String passport = rs.getString("passport_number");
                String flightCode = rs.getString("flight_code");
                String flightName = rs.getString("flight_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                String route = source + " → " + destination;
                String seat = rs.getString("seat_number");
                String journeyDate = rs.getString("journey_date");
                double price = rs.getDouble("price");
                String status = rs.getString("status");
                
                // Calculate revenue (80% refund for cancelled tickets)
                if (status.equals("CONFIRMED")) {
                    totalRevenue += price;
                } else if (status.equals("CANCELLED")) {
                    totalRevenue -= (price * 0.2); // 20% cancellation fee kept
                }
                
                Object[] row = {pnr, customerName, passport, flightCode, flightName, 
                               route, seat, journeyDate, "₹" + String.format("%.2f", price), status};
                model.addRow(row);
                count++;
            }
            
            // Update summary labels
            totalBookingsLabel.setText("Total Bookings: " + count);
            totalAmountLabel.setText("Total Revenue: ₹" + String.format("%.2f", totalRevenue));
            
            if (count == 0) {
                JOptionPane.showMessageDialog(this, 
                    "No payment records found!\nPlease book flights first.",
                    "No Data", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    count + " payment record(s) loaded successfully!\n\n" +
                    "Total Revenue: ₹" + String.format("%.2f", totalRevenue),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading payment details: " + ex.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        new Payment_Details();
    }
}
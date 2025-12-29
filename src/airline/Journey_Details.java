package airline;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Journey_Details extends JFrame implements ActionListener {
    
    JTable table;
    DefaultTableModel model;
    JButton refreshButton, closeButton;
    
    public Journey_Details() {
        setTitle("Journey Details");
        setSize(1200, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel title = new JLabel("JOURNEY DETAILS");
        title.setBounds(450, 20, 400, 35);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 102, 204));
        add(title);
        
        String[] columns = {"PNR", "Customer ID", "Customer Name", "Flight Code", 
                           "Source", "Destination", "Seat", "Journey Date", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 80, 1140, 450);
        add(scrollPane);
        
        refreshButton = new JButton("Refresh");
        refreshButton.setBounds(450, 550, 130, 35);
        refreshButton.setBackground(new Color(0, 102, 204));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.addActionListener(this);
        add(refreshButton);
        
        closeButton = new JButton("Close");
        closeButton.setBounds(620, 550, 130, 35);
        closeButton.setBackground(new Color(220, 20, 60));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.addActionListener(this);
        add(closeButton);
        
        loadJourneyDetails();
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == refreshButton) {
            loadJourneyDetails();
        } else if (e.getSource() == closeButton) {
            dispose();
        }
    }
    
    private void loadJourneyDetails() {
        model.setRowCount(0);
        
        try {
            Conn conn = new Conn();
            
            String query = "SELECT r.pnr_number, r.customer_id, c.name, " +
                          "r.flight_code, f.source, f.destination, " +
                          "r.seat_number, r.journey_date, r.status " +
                          "FROM reservation r " +
                          "JOIN customer c ON r.customer_id = c.customer_id " +
                          "JOIN flight f ON r.flight_code = f.flight_code " +
                          "ORDER BY r.booking_date DESC";
            
            ResultSet rs = conn.s.executeQuery(query);
            
            int count = 0;
            while (rs.next()) {
                String pnr = rs.getString("pnr_number");
                int customerId = rs.getInt("customer_id");
                String customerName = rs.getString("name");
                String flightCode = rs.getString("flight_code");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                String seat = rs.getString("seat_number");
                String journeyDate = rs.getString("journey_date");
                String status = rs.getString("status");
                
                Object[] row = {pnr, customerId, customerName, flightCode, 
                               source, destination, seat, journeyDate, status};
                model.addRow(row);
                count++;
            }
            
            if (count == 0) {
                JOptionPane.showMessageDialog(this, 
                    "No bookings found!\nPlease book flights first.",
                    "No Data", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    count + " booking(s) loaded successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        new Journey_Details();
    }
}
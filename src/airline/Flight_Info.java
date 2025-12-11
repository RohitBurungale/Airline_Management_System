package airline;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class Flight_Info extends JFrame {
    
    JTable table;
    DefaultTableModel model;
    JButton refreshButton, closeButton;
    
    public Flight_Info() {
        setTitle("Flight Information");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        // Title
        JLabel title = new JLabel("FLIGHT INFORMATION");
        title.setBounds(350, 20, 400, 35);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 102, 204));
        add(title);
        
        // Create table
        String[] columns = {"Flight Code", "Flight Name", "Source", "Destination", 
                           "Departure", "Arrival", "Date", "Capacity", "Price"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        
        // Table styling
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);
        
        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 80, 940, 400);
        add(scrollPane);
        
        // Refresh Button
        refreshButton = new JButton("Refresh");
        refreshButton.setBounds(350, 500, 130, 35);
        refreshButton.setBackground(new Color(0, 102, 204));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.addActionListener(e -> loadFlightData());
        add(refreshButton);
        
        // Close Button
        closeButton = new JButton("Close");
        closeButton.setBounds(520, 500, 130, 35);
        closeButton.setBackground(new Color(220, 20, 60));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.addActionListener(e -> dispose());
        add(closeButton);
        
        // Load data initially
        loadFlightData();
        
        setVisible(true);
    }
    
    private void loadFlightData() {
        // Clear existing data
        model.setRowCount(0);
        
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM flight ORDER BY flight_code";
            ResultSet rs = conn.s.executeQuery(query);
            
            int count = 0;
            while (rs.next()) {
                String flightCode = rs.getString("flight_code");
                String flightName = rs.getString("flight_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                String departure = rs.getString("departure_time");
                String arrival = rs.getString("arrival_time");
                String date = rs.getString("flight_date");
                int capacity = rs.getInt("capacity");
                double price = rs.getDouble("price");
                
                Object[] row = {flightCode, flightName, source, destination, 
                               departure, arrival, date, capacity, "₹" + price};
                model.addRow(row);
                count++;
            }
            
            if (count == 0) {
                JOptionPane.showMessageDialog(this, 
                    "No flights found in database!\nPlease add flights first.",
                    "No Data", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    count + " flights loaded successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading flight data: " + ex.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        new Flight_Info();
    }
}
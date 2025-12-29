package airline;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Mainframe extends JFrame implements ActionListener {
    
    JButton addCustomerBtn, flightInfoBtn, bookFlightBtn, journeyDetailsBtn;
    JButton cancelTicketBtn, paymentBtn, exitBtn;
    
    public Mainframe() {
        setTitle("Airline Management System - Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));
        
        JLabel title = new JLabel("AIRLINE MANAGEMENT SYSTEM");
        title.setBounds(200, 30, 500, 40);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 102, 204));
        add(title);
        
        JLabel welcome = new JLabel("Welcome to Dashboard");
        welcome.setBounds(280, 80, 300, 30);
        welcome.setFont(new Font("Arial", Font.PLAIN, 18));
        add(welcome);
        
        addCustomerBtn = createButton("Add Customer", 150, 150);
        flightInfoBtn = createButton("Flight Information", 450, 150);
        bookFlightBtn = createButton("Book Flight", 150, 230);
        journeyDetailsBtn = createButton("Journey Details", 450, 230);
        cancelTicketBtn = createButton("Cancel Ticket", 150, 310);
        paymentBtn = createButton("Payment Details", 450, 310);
        exitBtn = createButton("Exit", 300, 400);
        exitBtn.setBackground(new Color(220, 20, 60));
        
        setVisible(true);
    }
    
    private JButton createButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 200, 50);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(0, 102, 204));
        btn.setForeground(Color.WHITE);
        btn.addActionListener(this);
        add(btn);
        return btn;
    }
    
    public void actionPerformed(ActionEvent e)
 {
        if (e.getSource() == addCustomerBtn) 
            {
                   new Add_Customer();  // ← CHANGED THIS LINE!
        }  
        else if (e.getSource() == flightInfoBtn)
             {
                  new Flight_Info();
        } 
        else if (e.getSource() == bookFlightBtn)
             {
                      new Book_Flight();
        } 
            else if (e.getSource() == journeyDetailsBtn)
                 {
                        new Journey_Details();
        } else if (e.getSource() == cancelTicketBtn)
             {
                      new Cancel();
  } else if (e.getSource() == paymentBtn) {
                 new Payment_Details();
 } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }
    
    public static void main(String[] args) {
        new Mainframe();
    }
}
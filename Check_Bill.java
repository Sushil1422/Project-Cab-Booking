package Cab_Booking;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class Check_Bill extends JFrame implements ActionListener 
{

    JLabel l1, l2, l3, l4, l5, l6, l7;
    JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7;
    JButton b1, b2, b3;
    JPanel p1, p2, p3;
    Font f, f1;
    Choice ch1;
    public int price = 0;

    Check_Bill() 
    {

        super("Check Total Cab Bill");
        setLocation(50, 10);
        setSize(1100, 700);

        l1 = new JLabel("Check Total Cab Bill");
        l2 = new JLabel("Username");
        l3 = new JLabel("Name");
        l4 = new JLabel("Email");
        l5 = new JLabel("Address");
        l6 = new JLabel("Price");

        ch1 = new Choice();
        try 
        {
            Connection con = ConnectionClass.getConnection();
            Statement stm = con.createStatement();
            String q = "select * from customer";
            ResultSet rest = stm.executeQuery(q);
            while (rest.next()) 
            {
                ch1.add(rest.getString("username"));
            }

        } catch (Exception ex) 
        {
            ex.printStackTrace();
        }

        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();

        tf1.setEditable(false);
        tf2.setEditable(false);
        tf3.setEditable(false);
        tf4.setEditable(false);

        b1 = new JButton("InterCity Cab");
        b2 = new JButton("InterCity Cab");
        b3 = new JButton("Back");

        l1.setHorizontalAlignment(JLabel.CENTER);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 18);

        l1.setFont(f);
        l2.setFont(f1);
        l3.setFont(f1);
        l4.setFont(f1);
        l5.setFont(f1);
        l6.setFont(f1);

        tf1.setFont(f1);
        tf2.setFont(f1);
        tf3.setFont(f1);
        tf4.setFont(f1);
        ch1.setFont(f1);

        b1.setFont(f1);
        b2.setFont(f1);
        b3.setFont(f1);

        b1.setBackground(Color.YELLOW);
        b2.setBackground(Color.YELLOW);
        b3.setBackground(Color.YELLOW);

        b1.setForeground(Color.BLACK);
        b2.setForeground(Color.BLACK);
        b3.setForeground(Color.BLACK);

        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(7, 2, 10, 10));
        p2.add(l2);
        p2.add(ch1);
        p2.add(l3);
        p2.add(tf1);
        p2.add(l4);
        p2.add(tf2);
        p2.add(l5);
        p2.add(tf3);
        p2.add(l6);
        p2.add(tf4);
        p2.add(b1);
        p2.add(b2);
        p2.add(b3);

        p3 = new JPanel();
        p3.setLayout(new GridLayout(1, 1, 10, 10));

        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("Cab_Booking\\Icons\\Explore2.jpg"));
        Image img = ic.getImage().getScaledInstance(700, 300, Image.SCALE_DEFAULT);
        ImageIcon ic1 = new ImageIcon(img);
        l7 = new JLabel(ic1);
        p3.add(l7);

        setLayout(new BorderLayout(0, 0));
        add(p1, "North");
        add(p2, "Center");
        add(p3, "West");
        ch1.addMouseListener(new MouseAdapter() 
        {
            public void mouseClicked(MouseEvent aeg0) {
                try {
                    Connection con = ConnectionClass.getConnection();
                    Statement stm = con.createStatement();
                    String username = ch1.getSelectedItem();
                    String q1 = "select * from customer where usernane='" + username + "'";
                    ResultSet rest1 = stm.executeQuery(q1);
                    while (rest1.next()) {
                        tf1.setText(rest1.getString("name"));
                        tf2.setText(rest1.getString("email"));
                        tf3.setText(rest1.getString("address"));
                    }
                    rest1.close();
                } catch (Exception exx) {  
                    exx.printStackTrace();
                }
           }
        });
    }
         public void mousePerformed(ActionEvent e) {
        {
          if(e.getSource()==b1)
          {
              price=0;
              String username=ch1.getSelectedItem();
              try
              {
                Connection con = ConnectionClass.getConnection();
                Statement stm = con.createStatement();
                //String username = ch1.getSelectedItem();
                String q2 = "select price from intercity_cab where usernane='" + username + "'";
                ResultSet rest1 = stm.executeQuery(q2);
                while (rest1.next()) 
                {
                    price=price+Integer.parseInt(rest1.getString("price"));
                }
                tf4.setText(price+"");
                rest1.close();
               }
              catch (Exception eez) {  
                    eez.printStackTrace();
                }

              }
          }
        if(e.getSource()==b2)
        {
          price=0;
          String username=ch1.getSelectedItem();
          try
          {
                Connection con = ConnectionClass.getConnection();
                Statement stm = con.createStatement();
                String q3="select price from intracity_cab where username='"+username+"'";
                ResultSet rest1 = stm.executeQuery(q3);
                while(rest1.next())
                {
                    price=price+Integer.parseInt(rest1.getString("price"));
                    
                } tf4.setText(price+"");
                rest1.close();
          }
          catch(Exception ee)
          {
              ee.printStackTrace();
          }
        }
        if(e.getSource()==b3)
        {
            this.setVisible(false);
        }
    }


        public static void main(String[] args) 
    {
        new Check_Bill().setVisible(true);
    }
}


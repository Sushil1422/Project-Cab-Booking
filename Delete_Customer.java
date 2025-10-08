
package Cab_Booking;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class Delete_Customer extends JFrame implements ActionListener
{
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11;
    JButton bt1,bt2;
    JPanel p1,p2,p3;
    JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf9,tf7,tf8;
    Font f,f1;
    Choice ch;
    
    Delete_Customer()
    {
        super("Delete Customer");
        setLocation(50,10);
        setSize(980,700);
        
        f=new Font("Arial",Font.BOLD,25);
        f=new Font("Arial",Font.BOLD,18);
        
        ch=new Choice();
        
        try
        {
         Connection con f= ConnectionClass.getConnection();
         Statement stm=con.createStatement();
         String q="select username from customer";
         ResultSet rest=stm.executeQuery(q);
         while(rest.next())
         {
             ch.add(rest.getString("username"));
         }
            
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        
    
    l1=new JLabel("Delete Customer");
    l2=new JLabel("Username");
    l3=new JLabel("Name");
    l4=new JLabel("Age");
    l5=new JLabel("Date of Birth");
    l6=new JLabel("Address");
    l7=new JLabel("Phone");
    l8=new JLabel("Email");
    l9=new JLabel("Country");
    l10=new JLabel("Gender");
    l11=new JLabel("Adhar");

    tf1=new JTextField();
    tf2=new JTextField();
    tf3=new JTextField();
    tf4=new JTextField();
    tf5=new JTextField();
    tf6=new JTextField();
    tf7=new JTextField();
    tf8=new JTextField();
    tf9=new JTextField();
    
    tf1.setEditable(false);
    tf2.setEditable(false);
    tf3.setEditable(false);
    tf4.setEditable(false);
    tf5.setEditable(false);
    tf6.setEditable(false);
    tf7.setEditable(false);
    tf8.setEditable(false);
    tf9.setEditable(false);
    
    bt1=new JButton("Delete Customer");
    bt2=new JButton("Back");
    
    l1.setHorizontalAlignment(JLabel.CENTER);
    
    bt1.addActionListener(this);
    bt2.addActionListener(this);

    l1.setFont(f);
    l2.setFont(f1);
    l3.setFont(f1);
    l4.setFont(f1);
    l5.setFont(f1);
    l6.setFont(f1);
    l7.setFont(f1);
    l8.setFont(f1);
    l9.setFont(f1);
    l10.setFont(f1);
    l11.setFont(f1);
    ch.setFont(f1);
    
    tf1.setFont(f1);
    tf2.setFont(f1);
    tf3.setFont(f1);
    tf4.setFont(f1);
    tf5.setFont(f1);
    tf6.setFont(f1);
    tf7.setFont(f1);
    tf8.setFont(f1);
    tf9.setFont(f1);
    
    bt1.setFont(f1);
    bt2.setFont(f1);
   
    bt1.setBackground(Color.BLACK);
    bt2.setBackground(Color.RED);
    
    
    
    }
    public void actionerformed(ActionEvent e)
    {
        
    }
    

 public static void main(String[] args) 
    {
        new Delete_Customer().setVisible(true);
    }
}

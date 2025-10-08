
package Cab_Booking;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class Add_interCity_Driver extends JFrame implements ActionListener
{
        JLabel l1,l2,l3,l4,l5,l6,l7;
    JButton bt1,bt2;
    JPanel p1,p2,p3;
    JTextField tf1,tf2,tf3,tf4,tf5,tf6;
    JPasswordField pf;
    Font f,f1;
    
    Add_interCity_Driver()
    {    
       super("Add Intercity Driver");
       setLocation(450,50);
       setSize(450,400);
       
       f=new Font("Arial",Font.BOLD,20);
       f1=new Font("Arial",Font.BOLD,18);
       
       l1=new JLabel(" Add Intercity Driver");
       l2=new JLabel(" Driver Name :");
       l3=new JLabel(" Source :");
       l4=new JLabel(" Destination :");
       l5=new JLabel(" Car Name :");
       l6=new JLabel(" Price :");
       
       tf1=new JTextField();
       tf2=new JTextField();
       tf3=new JTextField();
       tf4=new JTextField();
       tf5=new JTextField();
      
        bt1=new JButton("Add Intercity Driver");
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
        
        tf1.setFont(f1);
        tf2.setFont(f1);
        tf3.setFont(f1);
        tf4.setFont(f1);
        tf5.setFont(f1);
        
        bt1.setFont(f1);
        bt2.setFont(f1);

        
        p1=new JPanel();
        p1.setLayout(new GridLayout(1,1,10,10));
        p1.add(l1);
        

        
        p2=new JPanel();
        p2.setLayout(new GridLayout(6,2,10,10));
        p2.add(l2);
        p2.add(tf1);
        p2.add(l3);
        p2.add(tf2);
        p2.add(l4);
        p2.add(tf3);
        p2.add(l5);
        p2.add(tf4);        
        p2.add(l6);
        p2.add(tf5);
        p2.add(bt1);
        p2.add(bt2);
        
        setLayout(new BorderLayout(10,10));
        add(p1,"North");
        add(p2,"Center");
        
        
    
    }
    
        public void actionPerformed(ActionEvent e)
        {
       if(e.getSource()==bt1)
        {
        String name=tf1.getText();
        String source=tf2.getText();
        String destination=tf3.getText();
        String car=tf4.getText();
        String price=tf5.getText();
        
        try
        {
         Connection con=ConnectionClass.getConnection();
         Statement stm=con.createStatement();
         String q="insert into intercity_driver(name,source,destination,car,price)values('"+name+"','"+source+"','"+destination+"','"+car+"','"+price+"')";
         int aa=stm.executeUpdate(q);
         if(aa==1)
         {
             JOptionPane.showMessageDialog(null,"Your data successfully Inserted.");
             this.setVisible(false);
         }
         else
         {
             JOptionPane.showMessageDialog(null,"Plese !,Fill oll details Carefully..");
             
         }
        }
        catch(Exception ee)
        {
            ee.printStackTrace();
        }
        }
        if(e.getSource()==bt2)
        {
            this.setVisible(false);
            new AdminSection().setVisible(true);
        }
                
            
        }
        public static void main(String [] args)
        {
           new Add_interCity_Driver().setVisible(true);
         
        }
}

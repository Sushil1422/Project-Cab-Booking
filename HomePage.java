package Cab_Booking;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class HomePage extends JFrame implements ActionListener
{
    JLabel l1;
    Font f,f1,f2;
    JPanel p1,p2;
    HomePage()
    {
      super("Cab Booking Home Page");
      setLocation(0,0);
      setSize(1500,800);
      
      ImageIcon ic=new ImageIcon(ClassLoader.getSystemResource("Cab_Booking\\Icons\\Explore2.jpg"));
      Image img=ic.getImage().getScaledInstance(1500,800,Image.SCALE_DEFAULT);
      ImageIcon ic1=new ImageIcon(img);
      l1=new JLabel(ic1);
      
      Font f=new Font("Lucida Fax",Font.BOLD,20);
      f1=new Font("Gadugi",Font.BOLD,30);
      f2=new Font("MS UI Gadugi",Font.BOLD,18);
      
      JMenuBar m1=new JMenuBar();
      
      JMenu men1=new JMenu("Customer Profile");
      JMenuItem ment1=new JMenuItem("Add Customer Profile");
      JMenuItem ment2=new JMenuItem("View Customer Profile");
      
      JMenu men2=new JMenu("Manage Customer");
      JMenuItem ment3=new JMenuItem("Update Customer Details");
      
      JMenu men3=new JMenu("Book Intracity");
      JMenuItem ment4=new JMenuItem("Book Intracity Cab");
      JMenuItem ment5=new JMenuItem("View Intracity Cab");
      
      JMenu men4=new JMenu("Book Intercity");
      JMenuItem ment6=new JMenuItem("Book Intercity Cab");
      JMenuItem ment7=new JMenuItem("View Intercity Cab");
      
      JMenu men5=new JMenu("Bill");
      JMenuItem ment8=new JMenuItem("Check Bill");
      
      JMenu men6=new JMenu("Delete");
      JMenuItem ment9=new JMenuItem("Delete Customer");
      
      JMenu men7=new JMenu("About");
      JMenuItem ment10=new JMenuItem("About");
      JMenuItem ment11=new JMenuItem("Exit");
      
      JMenu men8=new JMenu("Add Drivers ");
      JMenuItem ment12=new JMenuItem("Add IntraCity Driver");
      JMenuItem ment13=new JMenuItem("Add InterCity Driver");
      
      
      men1.add(ment1);
      men1.add(ment2);
      men2.add(ment3);
      men3.add(ment4);
      men3.add(ment5);
      men4.add(ment6);
      men4.add(ment7);
      men5.add(ment8);
      men6.add(ment9);
      men7.add(ment10);
      men7.add(ment11);
      men8.add(ment12);
      men8.add(ment13);
      
      m1.add(men1);
      m1.add(men2);
      m1.add(men3);
      m1.add(men4);
      m1.add(men5);
      m1.add(men6);
      m1.add(men7);
      m1.add(men7);
      m1.add(men8);
      
      m1.setBackground(Color.BLACK);
      
      men1.setForeground(Color.GRAY);
      men2.setForeground(Color.GRAY);
      men3.setForeground(Color.GRAY);
      men4.setForeground(Color.GRAY);
      men5.setForeground(Color.GRAY);
      men6.setForeground(Color.GRAY);
      men7.setForeground(Color.RED);
      men8.setForeground(Color.GRAY);
      
      ment1.setBackground(Color.BLACK);
      ment2.setBackground(Color.BLACK);
      ment3.setBackground(Color.BLACK);
      ment4.setBackground(Color.BLACK);
      ment5.setBackground(Color.BLACK);
      ment6.setBackground(Color.BLACK);
      ment7.setBackground(Color.BLACK);
      ment8.setBackground(Color.BLACK);
      ment9.setBackground(Color.BLACK);
      ment10.setBackground(Color.WHITE);
      ment11.setBackground(Color.WHITE);
      ment12.setBackground(Color.BLACK);
      ment13.setBackground(Color.BLACK);

      ment1.setForeground(Color.YELLOW);
      ment2.setForeground(Color.YELLOW);
      ment3.setForeground(Color.YELLOW); 
      ment4.setForeground(Color.YELLOW);
      ment5.setForeground(Color.YELLOW);
      ment6.setForeground(Color.YELLOW);
      ment7.setForeground(Color.YELLOW);
      ment8.setForeground(Color.YELLOW);
      ment9.setForeground(Color.YELLOW);
      ment10.setForeground(Color.BLACK);
      ment11.setForeground(Color.BLACK);
      ment12.setForeground(Color.YELLOW);
      ment13.setForeground(Color.YELLOW);
      
       
      setJMenuBar(m1);
      add(l1);
   }
    public void actionPerformed(ActionEvent ee)
    {
     String comnd=ee.getActionCommand();
     if(comnd.equals("Add Customer Profile"))
     {
         new Add_Customer();
        // this.setVisible(false);
     }
     else if(comnd.equals("View Customer Profile"))
     {
         new View_Customer().setVisible(true);
         //this.setVisible(false);
     }
     else if(comnd.equals("Update Customer Details"))
     {
         new Update_Customer().setVisible(true);
     }
     else if(comnd.equals("Book Cab"))
     {
         new Book_Cab().setVisible(true);
     }
     else if(comnd.equals("View Booking Cab"))
     {
         new View_BookedCab().setVisible(true);
     }
     else if(comnd.equals("Book Intracity Cab"))
     {
         new Book_Cab().setVisible(true);
     }
     //else if(comnd.equals("View Intracity Booking Cab"))
    // {
       //  new View_Intracity_Cab().setVisible(true);
    // }
     else if(comnd.equals("Book Intercity Booking Cab"))
     {
         new Book_interCity_Cab().setVisible(true);
     }
     else if(comnd.equals("View Intercity Booking Cab"))
     {
         new View_Intercity_Cab().setVisible(true);
     }
     else if(comnd.equals("Check Bill"))
     {
         new Check_Bill().setVisible(true);
     }
     else if(comnd.equals("Delete Customer"))
     {
         new Delete_Customer().setVisible(true);
     }
     else if(comnd.equal("About"))
     {
         new About().setVisible(true);
         
     }
     //else if(comnd.equals("Exit"))
     {
         System.exit(0);
     }
     //else if(comnd.equals("Add Intracity Driver"))
     {
         new Add_Intracity_Driver().setVisible(true);
     }
  //   else if(comnd.equals("Add Intercity Driver"))
     {
         new Add_interCity_Driver().setVisible(true);
     }
     else if(comnd.equals("Exit"))
     {
      System.exit(0);
     }
    }
    public static void main(String[] args)
    {
        new HomePage().setVisible(true);
    }
    
}

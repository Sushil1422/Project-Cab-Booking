
package Cab_Booking;

import java.awt.Font;
import javax.swing.JTable;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class View_BookedCab extends JFrame
{
    Font f;
    JTable t1;
    String x[]={"BookID","Username","Driver Name","Car","Source","Destination","Price"};
    String y[][]=new String[40][10];
    int i=0,j=0;
    
    View_BookedCab()
    {
        super("Booked Intracity Cab Details ");
        setSize(1300,400);
        setLocation(0,10);
        f=new Font("MS UI Gothic",Font.BOLD,17);
        
         try
        {
          Connection con=ConnectionClass.getConnection();
          Statement stm=con.createStatement(); 
          String q="select * from intracity_cab";
          ResultSet rest=stm.executeQuery(q);
          while(rest.next())
          {
              y[i][j++]=rest.getString("BookID");
              y[i][j++]=rest.getString("username");
              y[i][j++]=rest.getString("drivername");
              y[i][j++]=rest.getString("car");
              y[i][j++]=rest.getString("source");
              y[i][j++]=rest.getString("destination");
              y[i][j++]=rest.getString("price");

              i++;
              j=0;
          }
          t1=new JTable(y,x);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        t1.setFont(f);
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        
        
       //for scrolling
        JScrollPane js=new JScrollPane(t1);
        add(js);
    }
    public static void main(String [] args)
    {
        new View_BookedCab().setVisible(true);
    }
}

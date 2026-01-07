/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bank.management.project;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;



public class Deposit extends JFrame implements ActionListener {
    
    JButton dJB,bJB;
    JTextField aTF;
    String pass;
    
    
    Deposit(String pass){
    setLayout(null);
    this.pass=pass;
    
    ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
    Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    
    JLabel l1 = new JLabel(i3);
    l1.setBounds(0, 0, 900, 900);
    add(l1);
    
    JLabel l2 =new JLabel("Enter the amount you want to Deposit");
    l2.setForeground(Color.WHITE);
    l2.setFont(new Font("System", Font.BOLD, 16));
    l2.setBounds(170,300,400,20);
    l1.add(l2);
    
    aTF = new JTextField();
    aTF.setBackground(Color.white);
    aTF.setForeground(Color.BLACK);
    aTF.setFont(new Font("Raleway",Font.BOLD, 20));
    aTF.setBounds(170, 350, 320, 25);
    l1.add(aTF);
    
    dJB = new JButton("Deposit");
    dJB.setForeground(Color.black);
    dJB.setBackground(Color.white);
    dJB.setBounds(355,485,150,30);
    dJB.addActionListener(this);
    l1.add(dJB);
    
    bJB = new JButton("Back");
    bJB.setForeground(Color.black);
    bJB.setBackground(Color.white);
    bJB.setBounds(355,520,150,30);
    bJB.addActionListener(this);

    l1.add(bJB);
    
    
    setSize(900,900);
    getContentPane().setBackground(Color.white);
    setLocation(300,0);
    setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()== dJB){
            String depositA = aTF.getText();
            Date date = new Date();
            if(depositA.equals("")){
                JOptionPane.showMessageDialog(null, "Enter the valid amount");
            
            }
            else{
                
                
            try{    
            Conn conn =new Conn();
            String query = "insert into bank values('"+pass+"','"+date+"','deposit','"+depositA+"')";
            
            conn.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Rs " + depositA + " deposited successfully");
            setVisible(false);
            new Transactions(pass).setVisible(true);
            
            }catch(Exception e){
                System.out.println(e);
            }
                
            }
            
            
            
            
            
        }
        
        else if(ae.getSource()==bJB){
            setVisible(false);
            new Transactions(pass).setVisible(true);
        }
        
        
    }
    
    
    public static void main(String[] args){
       new Deposit("");
    
    }

    
        
        
    
}

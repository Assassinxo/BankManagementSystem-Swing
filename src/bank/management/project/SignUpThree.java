
package bank.management.project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public class SignUpThree extends JFrame implements ActionListener {
    
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton next, cancel;
    String formno;
    SignUpThree(String formno){
        this.formno=formno;
        setLayout(null);
        
        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setBounds(280,40,400,40);
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        add(l1);
        
        JLabel l2 = new JLabel("Account Type:");
        l2.setBounds(100,140,200,30);
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        add(l2);
        
        
        r1 = new JRadioButton("Saving Account");
        r1.setBounds(100,180,150,20);
        r1.setBackground(Color.WHITE);
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        add(r1);
        
        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setBounds(320,180,200,20);
        r2.setBackground(Color.WHITE);
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        add(r2);
        
        r3 = new JRadioButton("Current Account");
        r3.setBounds(100,220,150,20);
        r3.setBackground(Color.WHITE);
        r3.setFont(new Font("Raleway", Font.BOLD, 14));
        add(r3);
        
        r4 = new JRadioButton("Recurring Account");
        r4.setBounds(320,220,200,20);
        r4.setBackground(Color.WHITE);
        r4.setFont(new Font("Raleway", Font.BOLD, 14));
        add(r4);
        
       ButtonGroup BG1 = new ButtonGroup();
       BG1.add(r1);
       BG1.add(r2);
       BG1.add(r3);
       BG1.add(r4);
       
       JLabel card = new JLabel("Card Number");
        card.setBounds(100,280,200,30);
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        add(card);
        
        JLabel carddetail = new JLabel("Your 16 didgit card number");
        carddetail.setBounds(100,300,200,30);
        carddetail.setFont(new Font("Raleway", Font.BOLD, 12));
        add(carddetail);
        
        JLabel number = new JLabel("XXXX-XXXX-XXXX-2345");
        number.setBounds(330,280,200,30);
        number.setFont(new Font("Raleway", Font.BOLD, 14));
        add(number);
        
        JLabel pin = new JLabel("PIN");
        pin.setBounds(100,340,200,30);
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        add(pin);
        
        JLabel pindetail = new JLabel("Your 4 didgit pin number");
        pindetail.setBounds(100,360,200,30);
        pindetail.setFont(new Font("Raleway", Font.BOLD, 12));
        add(pindetail);
        
        JLabel pnumber = new JLabel("XXXX");
        pnumber.setBounds(330,340,200,30);
        pnumber.setFont(new Font("Raleway", Font.BOLD, 14));
        add(pnumber);
        
        JLabel services = new JLabel("Services Required");
        services.setBounds(100,400,200,30);
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        add(services);
        
        c1 = new JCheckBox("ATM");
        c1.setBounds(100,430,150,20);
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("Raleway", Font.BOLD, 14));
        add(c1);
        
        c2 = new JCheckBox("Internet Banking");
        c2.setBounds(300,430,150,20);
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("Raleway", Font.BOLD, 14));
        add(c2);
        
        c3 = new JCheckBox("Mobile Banking");
        c3.setBounds(100,460,150,20);
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("Raleway", Font.BOLD, 14));
        add(c3);
        
        c4 = new JCheckBox("Email & SMS alerts");
        c4.setBounds(300,460,150,20);
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("Raleway", Font.BOLD, 14));
        add(c4);
        
        c5 = new JCheckBox("Cheque Book");
        c5.setBounds(100,490,150,20);
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("Raleway", Font.BOLD, 14));
        add(c5);
        

        
        
        c6 = new JCheckBox("E-Statement");
        c6.setBounds(300,490,150,20);
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("Raleway", Font.BOLD, 14));
        add(c6);
        
        c7 = new JCheckBox("I herby declare that all the details are correct to my knowledge");
        c7.setBounds(100,530,600,30);
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleway", Font.BOLD, 14));
        add(c7);
        
        next = new JButton("Submit");
        next.setForeground(Color.WHITE);
       next.setBackground(Color.BLACK);
       next.setFont(new Font("Raleway", Font.BOLD, 14));
       next.setBounds(600, 660, 100, 30);
       next.addActionListener(this);
       add(next);
       
       cancel = new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
       cancel.setBackground(Color.BLACK);
       cancel.setFont(new Font("Raleway", Font.BOLD, 14));
       cancel.setBounds(490, 660, 100, 30);
       cancel.addActionListener(this);
       add(cancel);
       
       
        
        
        
        
        
        
        
        
        
        
        
        setSize(850,820);
        setLocation(350,0);
        setVisible(true);
        getContentPane().setBackground(Color.WHITE);
        
        
        
        
        
                
                
        
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==next){
            String accountType = null;
            if(r1.isSelected())
                accountType= "Saving Account";
            else if(r2.isSelected())
                accountType = "Fixed Deposit Account";
            else if(r3.isSelected())
                accountType= "Current Account";
           
            else if(r4.isSelected())
                accountType = "Recurring Account";
                
            
        
           Random random =new Random();
           
           String cardnum = "" + Math.abs(((random.nextLong() % 9000000000000000L) + 1000000000000000L));
           
           String cpin = "" + Math.abs(((random.nextInt() % 9000) + 1000));
           String facility ="";
           if(c1.isSelected())
               facility=facility+" ATM Card";
           if(c2.isSelected())
               facility=facility+" Internet Banking";
           if(c3.isSelected())
               facility=facility+" Mobile Banking";
            if(c4.isSelected())
               facility=facility+" Email and SMS";
            if(c5.isSelected())
               facility=facility+" Cheque Book";
           if(c6.isSelected())
               facility=facility+" E-Staatement";
           
           if (!c7.isSelected()) {
            JOptionPane.showMessageDialog(null, "Please accept the declaration");
            return;
            }
               
           try{
               if(accountType==null){
                   JOptionPane.showMessageDialog(null, "Account type is required");
                   
               }
               else{
                   Conn conn =new Conn();
                   String query1 = "insert into signupthree values('"+formno+"', '"+accountType+"', '"+cardnum+"', '"+cpin+"', '"+facility+"')";
                   String query2 = "insert into login values('"+formno+"', '"+cardnum+"', '"+cpin+"')"; 
                   conn.s.executeUpdate(query1);
                   conn.s.executeUpdate(query2);
                   
                   JOptionPane.showMessageDialog(null, "Account created successfully\nCard no: " + cardnum + "\nPIN: " + cpin);
                   setVisible(false);
                   new Deposit(cpin).setVisible(true);
               }
               
               
           } catch(Exception e){
               System.out.println(e);
               
           }
           
          
        }
        
        
        
        else if(ae.getSource()==cancel){
            setVisible(false);
            new Login().setVisible(true);
        }
        
        
    }

    
    public static void main(String[] args){
        new SignUpThree("");
    
}

}
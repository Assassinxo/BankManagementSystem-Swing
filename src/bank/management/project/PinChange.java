
package bank.management.project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
//import java.sql.*;




public class PinChange extends JFrame implements ActionListener{
    
    String pass;
    JPasswordField oldTF,newTF,confTF;
    
    JButton confirm,cancel;
    
    
    PinChange(String pass){
        this.pass =pass;
        
        setLayout(null);
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel l2 =new JLabel("Pin Change Menu");
        l2.setForeground(Color.ORANGE);
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(270,300,400,20);
        image.add(l2);
        
        JLabel l3 =new JLabel("Enter Old Pin");
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("System", Font.BOLD, 16));
        l3.setBounds(170,340,400,20);
        image.add(l3);
        
        oldTF = new JPasswordField();
        oldTF.setBackground(Color.white);
        oldTF.setForeground(Color.BLACK);
        oldTF.setFont(new Font("Raleway",Font.BOLD, 20));
        oldTF.setBounds(300, 340, 150, 25);
        image.add(oldTF);
        
        
        JLabel l4 =new JLabel("Enter New Pin");
        l4.setForeground(Color.WHITE);
        l4.setFont(new Font("System", Font.BOLD, 16));
        l4.setBounds(170,380,400,20);
        image.add(l4);
        
        newTF = new JPasswordField();
        newTF.setBackground(Color.white);
        newTF.setForeground(Color.BLACK);
        newTF.setFont(new Font("Raleway",Font.BOLD, 20));
        newTF.setBounds(300, 380, 150, 25);
        image.add(newTF);
        
        JLabel l5 =new JLabel("Confirm New Pin");
        l5.setForeground(Color.WHITE);
        l5.setFont(new Font("System", Font.BOLD, 16));
        l5.setBounds(170,420,400,20);
        image.add(l5);
        
        confTF = new JPasswordField();
        confTF.setBackground(Color.white);
        confTF.setForeground(Color.BLACK);
        confTF.setFont(new Font("Raleway",Font.BOLD, 20));
        confTF.setBounds(300, 420, 150, 25);
        image.add(confTF);
        
        
        confirm = new JButton("Confirm");
        confirm.setForeground(Color.black);
        confirm.setBackground(Color.white);
        confirm.setBounds(355,485,150,30);
        confirm.addActionListener(this);
        image.add(confirm);
    
    cancel = new JButton("Cancel");
    cancel.setForeground(Color.black);
    cancel.setBackground(Color.white);
    cancel.setBounds(355,520,150,30);
    cancel.addActionListener(this);
    image.add(cancel);
        
        
        
        
        getContentPane().setBackground(Color.white);
        setSize(900,900);
        setLocation(300,0);
        setVisible(true);
        
    
    
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==cancel){
            setVisible(false);
            new Transactions(pass).setVisible(true);
        
        }
        else if(ae.getSource()==confirm){
            String oldpin = oldTF.getText();
            String newpin = newTF.getText();
            String confpin = confTF.getText();
            
            if(!oldpin.equals(pass)){
                JOptionPane.showMessageDialog(null, "Incorrect Old pin");
                
                
            }
            else{
                if(newpin.equals(confpin)){
                    Conn conn = new Conn();
                    
                    try{
                        String query = "update login set pin = '"+newpin+"' where pin = '"+oldpin+"'";
                        String query1 ="update bank set pin = '"+newpin+"' where pin = '"+oldpin+"'";
                        String query2 = "update signupthree set pin = '"+newpin+"' where pin = '"+oldpin+"'";
                        conn.s.executeUpdate(query);
                        conn.s.executeUpdate(query1);
                        conn.s.executeUpdate(query2);
                        JOptionPane.showMessageDialog(null,"Pin updated successfully, new pin is: "+newpin);
                        setVisible(false);
                        new Login().setVisible(true);
                        
                    
                    }catch(Exception e){
                        System.out.println(e);
                    
                    }
                    
                
                }
                
                else{
                    JOptionPane.showMessageDialog(null, "New pin does not match");
                    
                    
                    
                    
                }
                
                
                
            }
            
            
            
            
        
        }
        
        
    }
    
    public static void main(String[] args){
        new PinChange("");
    }

    
    
}

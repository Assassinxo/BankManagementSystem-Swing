
package bank.management.project;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;


public class BalanceEnquiry extends JFrame implements ActionListener   {
    String pass;
    JButton back;
    
    BalanceEnquiry(String pass){
        this.pass=pass;
        
        
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        back = new JButton("Back");
        back.setForeground(Color.black);
        back.setBackground(Color.white);
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);
        
        Conn conn = new Conn();
        int balance =0;
        
        try{
            
            String query = "select * from bank where pin ='"+pass+"'";
            
            ResultSet rs = conn.s.executeQuery(query);
            
            while(rs.next()){
                if(rs.getString("type").equals("deposit")) {
                    balance+= Integer.parseInt(rs.getString("amount"));
                       
                
                
                       }
                else{
                    
                    balance-= Integer.parseInt(rs.getString("amount"));
                
                }
                
                
            
            
            
            }
            
           
        
        
        }catch(Exception e){System.out.println(e);}
        
         JLabel bal = new JLabel("Your current Balance is: " + balance);
            bal.setForeground(Color.ORANGE);
           bal.setFont(new Font("System", Font.BOLD, 16));
           bal.setBounds(220,300,400,20);
           image.add(bal);
        
        
        
        
        
        
        
        
        
        
        setSize(900,900);
        getContentPane().setBackground(Color.WHITE);
        setLocation(300,0);
        setVisible(true);
        
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()==back){
            setVisible(false);
            new Transactions(pass).setVisible(true);
        
        }
        
    }
    
    public static void main(String[] args){
        new BalanceEnquiry("");
        
    }
    
}

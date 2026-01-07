
package bank.management.project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JButton signIn,clear,signUp;
    JTextField cardTextField;
    JPasswordField pinTextField;
    
    Login(){
        getContentPane().setBackground(Color.white);
        setTitle("Automated Teller machine"); 
        setLayout(null);
        setSize(800,480);
        setLocation(350,200);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel jl1 = new JLabel(i3);
        jl1.setBounds(70,10,100,100);
        add(jl1);
        
        JLabel jl2 = new JLabel("Welcome to ATM");
        jl2.setBounds(200,40,400,40);
        jl2.setFont(new Font("Osward", Font.BOLD,38));
        add(jl2);
        
        JLabel jl3 = new JLabel("Card No:");
        jl3.setBounds(120,150,150,30);
        jl3.setFont(new Font("Oswald", Font.BOLD,28));
        add(jl3);
        
        cardTextField = new JTextField();
        cardTextField.setBounds(300,150,210,30);
        cardTextField.setFont(new Font("Arial",Font.BOLD,14 ));
        add(cardTextField);
        
        JLabel jl4 = new JLabel("PIN:");
        jl4.setBounds(120,220,400,40);
        jl4.setFont(new Font("Osward", Font.BOLD,28));
        add(jl4);
        
        pinTextField = new JPasswordField();
        pinTextField.setBounds(300,220,210,30);
        pinTextField.setFont(new Font("Arial",Font.BOLD,14 ));

        add(pinTextField);
        
        signIn = new JButton("SIGN IN");
        signIn.setBounds(300,300,100,30);
        signIn.setBackground(Color.black);
        signIn.setForeground(Color.WHITE);
        signIn.addActionListener(this);
        add(signIn);
        
        clear = new JButton("CLEAR");
        clear.setBounds(410,300,100,30);
        clear.setBackground(Color.black);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
        signUp = new JButton("SIGN UP");
        signUp.setBounds(300,350,210,30);
        signUp.setBackground(Color.black);
        signUp.setForeground(Color.WHITE);
        signUp.addActionListener(this);
        add(signUp);
        
        
        
        
        
        
        
        
        
        
       setVisible(true); 
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
       // throw new UnsupportedOperationException("Not supported yet."); 
       if(ae.getSource() == clear){
           cardTextField.setText("");
           pinTextField.setText("");
           
           
           
           
       }
       else if(ae.getSource()==signIn){
           Conn conn = new Conn();
           String cardNo = cardTextField.getText();
           String pass = pinTextField.getText();
           String query = "select * from login where card_num ='"+cardNo+"' and pin ='"+pass+"'";
           
           try{
               
               ResultSet rs = conn.s.executeQuery(query);
               if(rs.next()){
                   setVisible(false);
                   new Transactions(pass).setVisible(true);
                   
               }
               
               else{
                   JOptionPane.showMessageDialog(null,"Incorrect card no. or pin");
               }

           }catch(Exception e){
               System.out.println(e);
           }
           
       }
       else if(ae.getSource()==signUp){
           setVisible(false);
           new SignUpOne().setVisible(true);
           
       }
       
    }
    
    
    
    public static void main(String [] args){
        new Login();
        
    }

    
    
    
    
    
}

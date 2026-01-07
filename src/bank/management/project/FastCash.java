
package bank.management.project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.*;



public class FastCash extends JFrame implements ActionListener {
    
    JButton deposit,withdraw,miniS,fastCash, pinChange, balanceE, exit;
    String pass;
    
    FastCash(String pass){
        this.pass=pass;
        
        setLayout(null);
        setSize(900,900);
        setLocation(300,0);
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(900, 900,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text = new JLabel("Please select Withdrawal amount");
        text.setBounds(230, 300, 700, 35);
        text.setForeground(Color.red);
        text.setFont(new Font("Raleway", Font.BOLD, 14));
        image.add(text);
        
        deposit = new JButton("Rs 100");
        deposit.setForeground(Color.black);
        deposit.setBackground(Color.white);
        deposit.setBounds(170,415,150,30);
        deposit.addActionListener(this);
        image.add(deposit);
        
        withdraw = new JButton("Rs 500");
        withdraw.setForeground(Color.black);
        withdraw.setBackground(Color.white);
        withdraw.setBounds(355,415,150,30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        
        fastCash = new JButton("Rs 1000");
        fastCash.setForeground(Color.black);
        fastCash.setBackground(Color.white);
        fastCash.setBounds(170,450,150,30);
        fastCash.addActionListener(this);
        image.add(fastCash);
        
        miniS = new JButton("Rs 5000");
        miniS.setForeground(Color.BLACK);
        miniS.setBackground(Color.white);
        miniS.setBounds(355,450,150,30);
        miniS.addActionListener(this);
        image.add(miniS);
        
        pinChange = new JButton("Rs 10000");
        pinChange.setForeground(Color.BLACK);
        pinChange.setBackground(Color.white);
        pinChange.setBounds(170,485,150,30);
        pinChange.addActionListener(this);
        image.add(pinChange);
        
        balanceE = new JButton("Rs 20000");
        balanceE.setForeground(Color.BLACK);
        balanceE.setBackground(Color.white);
        balanceE.setBounds(355,485,150,30);
        balanceE.addActionListener(this);
        image.add(balanceE);
        
        exit = new JButton("Exit");
        exit.setForeground(Color.BLACK);
        exit.setBackground(Color.white);
        exit.setBounds(355,520,150,30);
        exit.addActionListener(this);
        image.add(exit);
        
        
        
        setUndecorated(true);
        setVisible(true);
        
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        //throw new UnsupportedOperationException("Not supported yet.");
        if(ae.getSource()==exit){
            setVisible(false);
            new Transactions(pass).setVisible(true);
            
            
            
        }else {
            setVisible(false);
            String wAmount = ((JButton)ae.getSource()).getText().substring(3);//Rs 1000 <=> 1000
            Conn c = new Conn();
            Date date = new Date();
            
            try{
                int balance =0;
                
                String query = "select * from bank where pin='"+pass+"'";
                ResultSet rs = c.s.executeQuery(query);
                
                while(rs.next()){
                    
                    if(rs.getString("type").equals("deposit")){
                        balance+= Integer.parseInt(rs.getString("amount"));
                    }
                    
                    else{
                        
                        balance-= Integer.parseInt(rs.getString("amount"));
                    }
                    
                    
                    
                }
                
                if(ae.getSource()!=exit && balance>= Integer.parseInt(wAmount)){
                        
                        String query1 = "insert into bank values('"+pass+"', '"+date+"','withdraw','"+wAmount+"')";
                        c.s.executeUpdate(query1);
                        JOptionPane.showMessageDialog(null, "Rs "+ wAmount+ " withdrawn successfully");
                        setVisible(false);
                        new Transactions(pass).setVisible(true);
                            
                            
                    }
                    else{
                        JOptionPane.showMessageDialog(null, "Insufficient balance");
                        return;

                    
                    }
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
            }catch(Exception e){
                System.out.println(e);
            }
            
            
            
            
            
            
            new Deposit(pass).setVisible(true);
            
        }
        
        
    }
    
    public static void main(String [] args){
        new FastCash("");
        
    }

    
    
}

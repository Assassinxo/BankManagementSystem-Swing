
package bank.management.project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Transactions extends JFrame implements ActionListener {
    
    JButton deposit,withdraw,miniS,fastCash, pinChange, balanceE, exit;
    String pass;
    
    Transactions(String pass){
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
        
        JLabel text = new JLabel("Please select your Transaction");
        text.setBounds(230, 300, 700, 35);
        text.setForeground(Color.GREEN);
        text.setFont(new Font("Raleway", Font.BOLD, 14));
        image.add(text);
        
        deposit = new JButton("Deposit");
        deposit.setForeground(Color.GREEN);
        deposit.setBackground(Color.white);
        deposit.setBounds(170,415,150,30);
        deposit.addActionListener(this);
        image.add(deposit);
        
        withdraw = new JButton("Withdraw");
        withdraw.setForeground(Color.RED);
        withdraw.setBackground(Color.white);
        withdraw.setBounds(355,415,150,30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        
        fastCash = new JButton("Fast Cash");
        fastCash.setForeground(Color.RED);
        fastCash.setBackground(Color.white);
        fastCash.setBounds(170,450,150,30);
        fastCash.addActionListener(this);
        image.add(fastCash);
        
        miniS = new JButton("Mini Statement");
        miniS.setForeground(Color.BLACK);
        miniS.setBackground(Color.white);
        miniS.setBounds(355,450,150,30);
        miniS.addActionListener(this);
        image.add(miniS);
        
        pinChange = new JButton("Change PIN");
        pinChange.setForeground(Color.BLACK);
        pinChange.setBackground(Color.white);
        pinChange.setBounds(170,485,150,30);
        pinChange.addActionListener(this);
        image.add(pinChange);
        
        balanceE = new JButton("Balance Inquiry");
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
            //setVisible(false);
            System.exit(0);
            
        }else if(ae.getSource()==deposit){
            setVisible(false);
            new Deposit(pass).setVisible(true);
            
        }else if(ae.getSource()==withdraw){
            setVisible(false);
            new Withdraw(pass).setVisible(true);
            
        }else if(ae.getSource()==fastCash){
            setVisible(false);
            new FastCash(pass).setVisible(true);
            
        }
        else if(ae.getSource()==pinChange){
            setVisible(false);
            new PinChange(pass).setVisible(true);
        }
        
        else if(ae.getSource()==balanceE){
        setVisible(false);
        new BalanceEnquiry(pass).setVisible(true);
        }
        
        else if(ae.getSource()==miniS){
        setVisible(false);
        new MiniStatement(pass).setVisible(true);
        }
        
        
    }
    
    public static void main(String [] args){
        new Transactions("");
        
    }

    
    
}


package bank.management.project;
import java.awt.*;
import javax.swing.*;
import java.sql.*;


public class MiniStatement extends JFrame {
    String pass;
    String cardnum;
    
    MiniStatement(String pass){
        setTitle("Mini Statement");
        this.pass =pass;
        
        setLayout(null);
        
        
        JTextArea mini = new JTextArea();
        
        mini.setEditable(false);
        
        
        JScrollPane sp = new JScrollPane(mini);
        sp.setBounds(20,200,400,200);
        sp.setBorder(null);
        add(sp);
        
        JLabel bank = new JLabel("The Great bank");
        bank.setBounds(130,20,200,20);
        bank.setFont(new Font("System", Font.BOLD, 14));
        add(bank);
        
        JLabel card = new JLabel();
        card.setBounds(20,80,300,20);
        card.setFont(new Font("System", Font.BOLD, 14));
        add(card);
        
        try{
            Conn c = new Conn();
            
            String query ="select * from login where pin ='"+pass+"'"; 
            ResultSet rs = c.s.executeQuery(query);
            
            while(rs.next()){
                card.setText("card number: "+ rs.getString("card_num").substring(0,4)+"XXXXXXXX" +rs.getString("card_num").substring(12));
                
            
            }
        
        }catch(Exception e){System.out.println(e);}
        
        try{
            Conn c = new Conn();
            
            //String query ="select * from login where pin ='"+pass+"'"; 
            ResultSet rs = c.s.executeQuery("SELECT * FROM BANK WHERE PIN ='"+pass+"'"); 
            
            while (rs.next()) {
              mini.append(
              rs.getString("date") + "  "
              + rs.getString("type") + "  "
              + rs.getString("amount") + "\n"
               );
            }
        
        }catch(Exception e){System.out.println(e);}
        
        
        
        
        
        
        
        setSize(400,600);
        getContentPane().setBackground(Color.white);
        setLocation(20,20);
        setVisible(true);
        
        
        
        
        
    
    
    
    
    }
    
    public static void main(String as[]){
        
        new MiniStatement("");
    
    }
    
}

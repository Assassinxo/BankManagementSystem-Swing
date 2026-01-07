
package bank.management.project;
import java.sql.*;

public class Conn {
    Connection c;
       Statement s;
    
    Conn(){
        
        try{
            //register the driver
            //Class.forName(com.mysql.cj.jdbc.Driver);
            //create connection, use Cinnection c;
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem","root","root");
            //create statement, use Statement s;
            s=c.createStatement();
            
            
            
        }catch(Exception e){
            System.out.println(e);
        
    }
    }
        
    
}

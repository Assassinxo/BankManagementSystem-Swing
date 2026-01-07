
package bank.management.project;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;


public class SignUpOne extends JFrame implements ActionListener{
    
    
    int random ;
            //System.out.println(random);
    
    JTextField nameTF, fnameTF, emailTF, addressTF, cityTF,stateTF, pincodeTF; 
    JButton next;
    JRadioButton male,female,maritalOther,married,unmarried;
    JDateChooser dobChooser;     
    
    SignUpOne(){
        
        Random ran =new Random();
        
        random = Math.abs((ran.nextInt() % 9000) + 1000);
        
        
       getContentPane().setBackground(Color.WHITE);
       setLayout(null);
       setSize(850,800);
       setLocation(350,10);
       
       
       JLabel formNo = new JLabel("Application Form No:" + random);
       formNo.setFont(new Font("Raleway", Font.BOLD, 38));
       formNo.setBounds(140, 20, 600, 40);
       add(formNo);
       
       JLabel personDetails = new JLabel("Page 1: Personal Details");
       personDetails.setFont(new Font("Raleway", Font.BOLD, 22));
       personDetails.setBounds(290, 80, 400, 30);
       add(personDetails);
       
       JLabel name = new JLabel("Name:");
       name.setFont(new Font("Raleway", Font.BOLD, 22));
       name.setBounds(100, 140, 100, 30);
       add(name);
       
       nameTF = new JTextField();
       nameTF.setFont(new Font("Raleway", Font.BOLD, 14));
       nameTF.setBounds(300, 140,310, 30);
       add(nameTF);
       
       
       JLabel fname = new JLabel("Father's Name:");
       fname.setFont(new Font("Raleway", Font.BOLD, 22));
       fname.setBounds(100, 190, 200, 30);
       add(fname);
       
       fnameTF = new JTextField();
       fnameTF.setFont(new Font("Raleway", Font.BOLD, 14));
       fnameTF.setBounds(300, 190,310, 30);
       add(fnameTF);
       
       JLabel dob = new JLabel("Date of Birth:");
       dob.setFont(new Font("Raleway", Font.BOLD, 22));
       dob.setBounds(100, 240, 200, 30);
       add(dob);
       
       dobChooser = new JDateChooser();
       dobChooser.setFont(new Font("Raleway", Font.BOLD, 14));
       dobChooser.setBounds(300,240,310,30);
       add(dobChooser);
       

       
       JLabel gender = new JLabel("Gender:");
       gender.setFont(new Font("Raleway", Font.BOLD, 22));
       gender.setBounds(100, 290, 200, 30);
       add(gender);
       
       male = new JRadioButton("Male");
       male.setBounds(300, 290, 150, 30);
       male.setBackground(Color.WHITE);
       add(male);
       
       female = new JRadioButton("Female");
       female.setBounds(460, 290, 150, 30);
       female.setBackground(Color.WHITE);
       add(female);
       
       ButtonGroup genderBG = new ButtonGroup();
       genderBG.add(male);
       genderBG.add(female);
       
       JLabel email = new JLabel("Email Address:");
       email.setFont(new Font("Raleway", Font.BOLD, 22));
       email.setBounds(100, 340, 200, 30);
       add(email);
       
       emailTF = new JTextField();
       emailTF.setFont(new Font("Raleway", Font.BOLD, 14));
       emailTF.setBounds(300, 340,310, 30);
       add(emailTF);
       
       
       
       JLabel maritalStatus = new JLabel("Marital Status:");
       maritalStatus.setFont(new Font("Raleway", Font.BOLD, 22));
       maritalStatus.setBounds(100, 390, 200, 30);
       add(maritalStatus);
       
       married = new JRadioButton("Married");
       married.setBounds(300,390,100,30);
       married.setBackground(Color.WHITE);
       add(married);
       
       unmarried = new JRadioButton("Unmarried");
       unmarried.setBounds(420,390,100,30);
       unmarried.setBackground(Color.WHITE);
       add(unmarried);
       
       maritalOther = new JRadioButton("Other");
       maritalOther.setBounds(550,390,100,30);
       maritalOther.setBackground(Color.WHITE);
       add(maritalOther);
       
       ButtonGroup maritalBG = new ButtonGroup();
       maritalBG.add(married);
       maritalBG.add(unmarried);
       maritalBG.add(maritalOther);
       
       JLabel address = new JLabel("Address:");
       address.setFont(new Font("Arial", Font.BOLD, 22));
       address.setBounds(100, 440, 200,30);
       add(address);
       
       addressTF = new JTextField();
       addressTF.setFont(new Font("Raleway", Font.BOLD, 14));
       addressTF.setBounds(300, 440,310, 30);
       add(addressTF);
       
       JLabel city = new JLabel("City:");
       city.setFont(new Font("Arial", Font.BOLD, 22));
       city.setBounds(100, 490, 200,30);
       add(city);
       
       cityTF = new JTextField();
       cityTF.setFont(new Font("Raleway", Font.BOLD, 14));
       cityTF.setBounds(300, 490,310, 30);
       add(cityTF);
       
       JLabel state = new JLabel("State:");
       state.setFont(new Font("Arial", Font.BOLD, 22));
       state.setBounds(100, 540, 200,30);
       add(state);
       
       stateTF = new JTextField();
       stateTF.setFont(new Font("Raleway", Font.BOLD, 14));
       stateTF.setBounds(300, 540,310, 30);
       add(stateTF);
       
       JLabel pincode = new JLabel("Pin Code:");
       pincode.setFont(new Font("Arial", Font.BOLD, 22));
       pincode.setBounds(100, 590, 200,30);
       add(pincode);
       
       pincodeTF = new JTextField();
       pincodeTF.setFont(new Font("Raleway", Font.BOLD, 14));
       pincodeTF.setBounds(300, 590,310, 30);
       add(pincodeTF);
       
       next = new JButton("Next");
       next.setForeground(Color.WHITE);
       next.setBackground(Color.BLACK);
       next.setFont(new Font("Raleway", Font.BOLD, 14));
       next.setBounds(620, 660, 80, 30);
       next.addActionListener(this);
       add(next);
       
       
       
       
       
       
       
       
       
   setVisible(true);    
    
    
}
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        //throw new UnsupportedOperationException("Not supported yet."); 
        String formno =""  + random; //int
        String name = nameTF.getText();
        String fname = fnameTF.getText();
        String email = emailTF.getText();
        String address = addressTF.getText();
        //String dob = dobChooser.toString();
        String dob =  ((JTextField) dobChooser.getDateEditor().getUiComponent()).getText();
        
        String gender = null;
        if(male.isSelected())
            gender ="Male";
        else if(female.isSelected())
            gender ="Female";
        
        String marital=null;
        
        if(married.isSelected())
            marital="Married";
        else if(unmarried.isSelected())
            marital= "Unmarried";
        else if(maritalOther.isSelected())
            marital ="Other";
        
        String city = cityTF.getText();
        String state = stateTF.getText();
        String pincode = pincodeTF.getText();
       
        
        try{
            if(name.equals(""))
                JOptionPane.showMessageDialog(null, "Name is required");
            else{
                Conn c = new Conn();
                String query = "insert into signupone values('"+formno+"', '"+name+"','"+fname+"','"+email+"','"+gender+"','"+address+"', '"+dob+"'"
                        + ",'"+marital+"','"+city+"','"+state+"', '"+pincode+"')";
                
                c.s.executeUpdate(query);
                setVisible(false);
                new SignUpTwo(formno).setVisible(true);
            }
        
        
        }catch(Exception e){
            System.out.println(e);
            
            
        }
        
        
    }
    
    
    


public static void main(String[] args){
    new SignUpOne();
}

    
}


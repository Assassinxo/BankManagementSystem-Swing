
package bank.management.project;

import javax.swing.*;
import java.awt.*;

import java.awt.event.*;


public class SignUpTwo extends JFrame implements ActionListener{
    
    
    
    JTextField panTF, aadharTF; 
    JButton next;
    JRadioButton yes,no,syes,sno;
    //JDateChooser dobChooser;  
    JComboBox religionJCB, categoryJCB, incomeJCB, eqJCB, occJCB;
    String formNo;
    
    SignUpTwo(String formNo){
        
        
        
       this.formNo =formNo;
       getContentPane().setBackground(Color.WHITE);
       setLayout(null);
       setSize(850,800);
       setLocation(350,10);
       
       
       
      
       
       JLabel additionalDetails = new JLabel("Page 2: Additional Details");
       additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
       additionalDetails.setBounds(290, 80, 400, 30);
       add(additionalDetails);
       
       JLabel religion = new JLabel("Religion:");
       religion.setFont(new Font("Raleway", Font.BOLD, 22));
       religion.setBounds(100, 140, 100, 30);
       add(religion);
       
       String [] religionList = {"Hindu","Muslim","Christian","Sikh","Other"};
       
       religionJCB = new JComboBox(religionList);
       religionJCB.setBounds(300, 140,310, 30);
       religionJCB.setBackground(Color.WHITE);
       add(religionJCB);
       
             
       
       
       JLabel category = new JLabel("Category:");
       category.setFont(new Font("Raleway", Font.BOLD, 22));
       category.setBounds(100, 190, 200, 30);
       add(category);
       
       String [] categoryList = {"General", "OBC","SC","ST","Other"};
       
       categoryJCB = new JComboBox(categoryList);
       categoryJCB.setBounds(300, 190,310, 30);
       categoryJCB.setBackground(Color.WHITE);
       add(categoryJCB);
       
       JLabel income = new JLabel("Income");
       income.setFont(new Font("Raleway", Font.BOLD, 22));
       income.setBounds(100, 240, 200, 30);
       add(income);
       
       String [] incomeList = {"Null", "<1,50,000","<2,00,000","<5,00,000"};
       
       incomeJCB = new JComboBox(incomeList);
       incomeJCB.setBackground(Color.WHITE);
       incomeJCB.setBounds(300,240,310,30);
       add(incomeJCB);
       

       
       JLabel edu = new JLabel("Educational");
       edu.setFont(new Font("Raleway", Font.BOLD, 22));
       edu.setBounds(100, 290, 200, 30);
       add(edu);
       
      
       
      
       
       JLabel qual = new JLabel("Qualification:");
       qual.setFont(new Font("Raleway", Font.BOLD, 22));
       qual.setBounds(100, 315, 200, 30);
       add(qual);
       
       String eqList[] = {"Primary","Secondary", "Diploma","Bacheclor","Masters","PhD"};
       eqJCB = new JComboBox(eqList);
       eqJCB.setBounds(300, 315,310, 30);
       add(eqJCB);
       
      
       
       
       
       
       
       JLabel occupation = new JLabel("Occupation:");
       occupation.setFont(new Font("Raleway", Font.BOLD, 22));
       occupation.setBounds(100, 390, 200, 30);
       add(occupation);
       
       
       String occList[] = {"Salaried","Businness", "Self Employed","unemployed","Other","Civil Services"};
       occJCB = new JComboBox(occList);
       occJCB.setBounds(300, 390,310, 30);
       add(occJCB);
       
       
       
       JLabel pan = new JLabel("PAN Number:");
       pan.setFont(new Font("Arial", Font.BOLD, 22));
       pan.setBounds(100, 440, 200,30);
       add(pan);
       
       panTF = new JTextField();
       panTF.setFont(new Font("Raleway", Font.BOLD, 14));
       panTF.setBounds(300, 440,310, 30);
       add(panTF);
       
       JLabel aadhar = new JLabel("Aadhar Number:");
       aadhar.setFont(new Font("Arial", Font.BOLD, 22));
       aadhar.setBounds(100, 490, 200,30);
       add(aadhar);
       
       aadharTF = new JTextField();
       aadharTF.setFont(new Font("Raleway", Font.BOLD, 14));
       aadharTF.setBounds(300, 490,310, 30);
       add(aadharTF);
       
       JLabel seniorCitizen = new JLabel("Senior Citizen:");
       seniorCitizen.setFont(new Font("Arial", Font.BOLD, 22));
       seniorCitizen.setBounds(100, 540, 200,30);
       add(seniorCitizen);
       
       yes = new JRadioButton("Yes");
       yes.setBounds(300, 540, 150, 30);
       yes.setBackground(Color.WHITE);
       add(yes);
       
       no = new JRadioButton("No");
       no.setBounds(460, 540, 150, 30);
       no.setBackground(Color.WHITE);
       add(no);
       
       ButtonGroup scBG = new ButtonGroup();
       scBG.add(yes);
       scBG.add(no);
       
      
       
       
       
       JLabel existingA = new JLabel("Existing Account:");
       existingA.setFont(new Font("Arial", Font.BOLD, 22));
       existingA.setBounds(100, 590, 200,30);
       add(existingA);
       
       syes = new JRadioButton("Yes");
       syes.setBounds(300, 590, 150, 30);
       syes.setBackground(Color.WHITE);
       add(syes);
       
       sno = new JRadioButton("No");
       sno.setBounds(460, 590, 150, 30);
       sno.setBackground(Color.WHITE);
       add(sno);
       
       ButtonGroup scEA = new ButtonGroup();
       scEA.add(syes);
       scEA.add(sno);
       
       next = new JButton("Next");
       next.setForeground(Color.WHITE);
       next.setBackground(Color.BLACK);
       next.setFont(new Font("Raleway", Font.BOLD, 14));
       next.setBounds(620, 660, 80, 30);
       next.addActionListener(this);
       add(next);
       
       
       
       
       
       
       
       
       
   setVisible(true);  
   setTitle("New Account Application form Page-2");
    
    
}
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        //throw new UnsupportedOperationException("Not supported yet."); 
        String religion = (String) religionJCB.getSelectedItem();
        String category = (String) categoryJCB.getSelectedItem();
        String income = (String) incomeJCB.getSelectedItem();
        String eq = (String) eqJCB.getSelectedItem();
        String occ = (String) occJCB.getSelectedItem();
        
        
        String sencit = null;
        if(yes.isSelected())
            sencit ="Yes";
        else if(no.isSelected())
            sencit ="No";
        
        String exac =null;
        
        if(syes.isSelected())
            exac="Yes";
        else if(sno.isSelected())
            exac= "No";
        
        
        String panno = panTF.getText();
        String aadharno = aadharTF.getText();
        
       
        
        try{
            if(panno.equals(""))
                JOptionPane.showMessageDialog(null, "PAN is required");
            else{
                Conn c = new Conn();
                String query = "insert into signuptwo values('"+formNo+"','"+religion+"', '"+category+"','"+income+"','"+eq+"','"+occ+"','"+panno+"', '"+aadharno+"'"
                        + ",'"+sencit+"','"+exac+"')";
                
                c.s.executeUpdate(query);
                
                setVisible(false);
                new SignUpThree(formNo).setVisible(true);
            }
        
        
        }catch(Exception e){
            System.out.println(e);
            
            
        }
        
        
    }
    
    
    


public static void main(String[] args){
    new SignUpTwo("");
}

    
}



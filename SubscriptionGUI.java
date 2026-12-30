import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.io.BufferedReader;

public class SubscriptionGUI extends JFrame 
{
    private ArrayList<AImodel> aimodel=new ArrayList<>();
    
    private JPanel stype,planPanel,centralPanel,ptype,rightPanel,leftPanel,btnPanel;
    
    private JRadioButton proBtn,personalBtn;
    
    private JTextField modelNameF,priceField,parameterCountF,contextWindowF,propmtQuotaF,memberSlotF;
    private JTextField reponseLengthF,promptText,memberNameF,indexField,additionalTokensF;
    
    private JButton submitBtn, proPBtn, perPBtn, displayAllBtn,clearBtn,send,checkTypeBtn,addMember,remMember,buyT;
    private JButton importBtn, exportBtn;
    
    private JTextArea displayArea;

    private String subPlan="",memName,modelName;
    
    private JLabel prompts,response;
    
    private int slot,parameterCount,availableTokens,contextWindow,additionalTokens;
    private float price ;
    private Dimension btnSize ;
    
   
    
    //----------------------------------------------------------
    //making a contrcutor for the subscription gui
    //----------------------------------------------------------
    public SubscriptionGUI(){//adjusting the frame settings
     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     setTitle("Subscription Plan Manager");
     setSize(1000, 600);
     setLocationRelativeTo(null);
     
     
     //---------------------------------------------------------------
     //central Panel 
     //------------------------------------------------
     centralPanel=new JPanel();
     centralPanel.setLayout(new BorderLayout());
     JPanel basicInfoPanel=new JPanel();
     basicInfoPanel.setLayout(new BoxLayout(basicInfoPanel, BoxLayout.Y_AXIS));
     JPanel basicInfo=new JPanel(new FlowLayout());
     
     JLabel model=new JLabel("Model:");
     modelNameF=new JTextField(10);
     
     JLabel priceF=new JLabel("Price");
     priceField=new JTextField(5);
     
     JLabel parameter=new JLabel("Parameter Count:");
     parameterCountF=new JTextField(5);
     
     JLabel context=new JLabel("Context Window");
     contextWindowF=new JTextField(5);
     
     ptype=new JPanel(new FlowLayout());
    
     prompts=new JLabel("Enter The prompt");
     promptText=new JTextField(25);
     prompts.setVisible(false);
     promptText.setVisible(false);
     
     
     response=new JLabel("Response Lenght");
     reponseLengthF=new JTextField(10);
     send=new JButton(">");
     response.setVisible(false);
     reponseLengthF.setVisible(false);
     send.setVisible(false);
     
     
     proBtn=new JRadioButton("Pro Plan");
     personalBtn=new JRadioButton("Personal Plan");
     //----------------------------------------------------------------------
     //adding button group to make sure that we can only select one option
     //---------------------------------------------------------------------
     ButtonGroup pln=new ButtonGroup();
     pln.add(proBtn);
     pln.add(personalBtn);
             
     //------------------------------------------------------
     //subscription Type panel 
     //-----------------------------------------------------
     stype=new JPanel(new FlowLayout());
     stype.add(new JLabel("Select your subscription type"));
     stype.add(proBtn);
     stype.add(personalBtn);
     
     basicInfoPanel.add(stype);
     
     ptype.add(prompts);
     ptype.add(promptText);
     ptype.add(response);
     ptype.add(reponseLengthF);
     ptype.add(send);
     
     basicInfo.add(model);
     basicInfo.add(modelNameF);
     basicInfo.add(priceF);
     basicInfo.add(priceField);
     basicInfo.add(parameter);
     basicInfo.add(parameterCountF);
     basicInfo.add(context);
     basicInfo.add(contextWindowF);
     basicInfo.add(ptype);
     
     basicInfoPanel.add(basicInfo);
     basicInfoPanel.add(ptype);
     centralPanel.add(basicInfoPanel,BorderLayout.SOUTH);
     
     displayArea = new JTextArea(10, 70);
     displayArea.setEditable(false);
     centralPanel.add(new JScrollPane(displayArea), BorderLayout.CENTER);
        
     add(centralPanel,BorderLayout.CENTER);
     //--------------------------------------------------------------------
     //Right Panel
     //-----------------------------------------------------------------
    rightPanel = new JPanel();
    rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
    //rightPanel.setBackground(Color.BLACK);
    rightPanel.setBorder(BorderFactory.createTitledBorder("Features"));
    
    
    indexField = new JTextField(10);
    indexField.setMaximumSize(indexField.getPreferredSize());
    // adding some space
    

    
    rightPanel.add(Box.createVerticalStrut(5));
    rightPanel.add(Box.createVerticalStrut(10));
    
    
    add(rightPanel, BorderLayout.EAST); 
//----------------------------------------------------------------------
//leftPanel
//----------------------------------------------------------------------
    leftPanel = new JPanel();
    leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
    leftPanel.setBorder(BorderFactory.createTitledBorder("Options"));
    JLabel indexLabel = new JLabel("Index:");
    indexField = new JTextField(10);
    indexField.setMaximumSize(indexField.getPreferredSize());
    btnPanel = new JPanel();
    btnPanel.setLayout(new BoxLayout(btnPanel, BoxLayout.Y_AXIS));
        
        
        displayAllBtn = new JButton("Display All");
        clearBtn = new JButton("Clear All");
        checkTypeBtn = new JButton("Check Type");
        submitBtn=new JButton("Show Plan");
        importBtn = new JButton("Import data");
        exportBtn = new JButton("Save data");

        btnPanel.add(submitBtn);
        
        btnPanel.add(checkTypeBtn);
        btnPanel.add(displayAllBtn);
        btnPanel.add(clearBtn);
        btnPanel.add(Box.createVerticalStrut(10));
        btnPanel.add(importBtn);
        btnPanel.add(exportBtn);
     btnSize = new Dimension(150, 30);

    submitBtn.setMaximumSize(btnSize);
    
    importBtn.setMaximumSize(btnSize);
    exportBtn.setMaximumSize(btnSize);
    checkTypeBtn.setMaximumSize(btnSize);
    displayAllBtn.setMaximumSize(btnSize);
    clearBtn.setMaximumSize(btnSize);
    // adding some space
    leftPanel.add(Box.createVerticalStrut(10));
    leftPanel.add(indexLabel);
    leftPanel.add(Box.createVerticalStrut(5));
    leftPanel.add(indexField);
    leftPanel.add(Box.createVerticalStrut(10));
    leftPanel.add(btnPanel);
    add(leftPanel, BorderLayout.WEST); 
     //--------------------------------------------------------------------
     //adding action listener to the buttons to selecet the required plan
     //---------------------------------------------------------------------------
     proBtn.addActionListener(e->plan("pro"));
     personalBtn.addActionListener(e->plan("personal"));
    // proPBtn.addActionListener(e->actionPerformed());
     //perPBtn.addActionListener(e->actionPerformed());
     submitBtn.addActionListener(e->showInfo());
     checkTypeBtn.addActionListener(e->checkSubType());
     clearBtn.addActionListener(e->clearAll());
     displayAllBtn.addActionListener(e->displayAllPlan());
     send.addActionListener(e->sendPrompt());
     importBtn.addActionListener(e->importPlans());
     exportBtn.addActionListener(e->exportPlans());
}
//-----------------------------------------------------------------------------
//file handlinng
//---------------------------------------------------------------------------
//read file
private void importPlans(){
        try(BufferedReader reader = new BufferedReader(new FileReader("plans.txt")))
    {
        String line;

        aimodel.clear();

        while((line = reader.readLine()) != null)
        {
            String[] data = line.split(",");

            String type = data[0];
            String modelName = data[1];
            float price = Float.parseFloat(data[2]);
            int parameterCount = Integer.parseInt(data[3]);
            int contextWindow = Integer.parseInt(data[4]);

            if(type.equals("Pro Plan"))
            {
                int slot = Integer.parseInt(data[5]);

                ProPlan p = new ProPlan(
                    modelName,
                    price,
                    parameterCount,
                    contextWindow,
                    slot
                );

                aimodel.add(p);
            }

            else if(type.equals("Personal Plan"))
            {
                int availableTokens = Integer.parseInt(data[5]);

                PersonalPlan p = new PersonalPlan(
                    modelName,
                    price,
                    parameterCount,
                    contextWindow,
                    availableTokens
                );

                aimodel.add(p);
            }
        }

        JOptionPane.showMessageDialog(this,"Plans Imported Successfully");

    }

    catch(IOException e)
    {
        JOptionPane.showMessageDialog(this,"Error Reading File: " + e.getMessage());

        displayArea.append("Error reading file: " + e.getMessage() + "\n");
    }
    
    }

//write in file
private void exportPlans(){
    try(FileWriter writer=new FileWriter("plans.txt",true))
        {

            for (AImodel v:aimodel)
            {
                if(v instanceof ProPlan)
                {
                    ProPlan c=(ProPlan)v;
                    writer.write("Pro Plan,"+c.getModelName()+","+c.getPrice()+","+
                        c.getParameterCount()+","+c.getContextWindow()+","+c.getSlot()+"\n");}

                else if(v instanceof PersonalPlan)
                {
                    PersonalPlan b=(PersonalPlan)v;
                    writer.write("Personal Plan,"+b.getModelName()+","+b.getPrice()+","+
                        b.getParameterCount()+","+b.getContextWindow()+","+b.getAvailableTokens()+"\n");}
                }
            
            JOptionPane.showMessageDialog(this,"Saved Successfully");
        }
        catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error Saving File:"+e.getMessage());
            displayArea.append("Error saving file:"+e.getMessage()+"\n");
        }
}
//-----------------------------------------------------------------------------------------------------------
//method for sending propmt
//-----------------------------------------------------------------------------------------------------------
private void sendPrompt() {

    if (promptText.getText().trim().isEmpty()) {
        displayArea.append("Enter valid prompt\n");
    } 
    else {

        int index = getIndex();

        if (index != -1) {

            try {
                int tokenLength = Integer.parseInt(reponseLengthF.getText().trim());

            
                AImodel model = aimodel.get(index);

                String result = model.prompt(promptText.getText(), tokenLength);

                displayArea.append(result + "\n");

            } catch (NumberFormatException e) {
                displayArea.append("Enter a valid number for response length\n");
            }

        }


    }
}

private void plan(String type){
    //--------------------------------------------------------------
    //making different features for pro plan and personal plan
    //--------------------------------------------------------------
    subPlan= type;
    rightPanel.removeAll(); // clearing old components
    rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

    if(type.equals("pro")) 
        {
            memberSlotF = new JTextField(10);
            memberSlotF.setMaximumSize(memberSlotF.getPreferredSize());
            memberNameF = new JTextField(10);
            memberNameF.setMaximumSize(memberNameF.getPreferredSize());
            

            rightPanel.add(new JLabel("Member Slot:"));
            rightPanel.add(memberSlotF);

          
            
            proPBtn = new JButton("Add Pro Plan");
            proPBtn.setMaximumSize(btnSize);
            rightPanel.add(proPBtn); 
            
            rightPanel.add(Box.createVerticalStrut(30));
            rightPanel.add(new JLabel("Member Name:"));
            rightPanel.add(memberNameF);
            addMember=new JButton("Add Member");
            addMember.setMaximumSize(btnSize);
            rightPanel.add(addMember);
            remMember=new JButton("Remove Member");
            remMember.setMaximumSize(btnSize);
            rightPanel.add(remMember);;

            addMember.addActionListener(e->addMemberM(memName));
            remMember.addActionListener(e->remMemberM(memName));
            proPBtn.addActionListener(e->actionPerformed());


        }
        else if(type.equals("personal")) 
        {
         
            propmtQuotaF = new JTextField(10);
            propmtQuotaF.setMaximumSize(propmtQuotaF.getPreferredSize());
            additionalTokensF = new JTextField(10);
            additionalTokensF.setMaximumSize(additionalTokensF.getPreferredSize());
            
            rightPanel.add(new JLabel("Prompt Quota"));
            rightPanel.add(propmtQuotaF);
            perPBtn = new JButton("Add Personal Plan");
            perPBtn.setMaximumSize(btnSize);
            rightPanel.add(perPBtn);
            
            rightPanel.add(Box.createVerticalStrut(30));
            rightPanel.add(new JLabel("Additional Tokens:"));
            rightPanel.add(additionalTokensF);
            buyT=new JButton("Buy Tokens");
            buyT.setMaximumSize(btnSize);
            rightPanel.add(buyT);
            buyT.addActionListener(e->buyTokens());
            perPBtn.addActionListener(e->actionPerformed());
        }
        
        rightPanel.revalidate();
        rightPanel.repaint();
    }
private void clearAll(){
    if(modelNameF !=null){modelNameF.setText("");}
    if(priceField !=null){priceField.setText("");}
    if(parameterCountF !=null){parameterCountF.setText("");}
    if(contextWindowF !=null){contextWindowF.setText("");}
    if( propmtQuotaF  !=null){propmtQuotaF.setText("");}
    if(memberSlotF !=null){memberSlotF.setText("");}
    if(reponseLengthF !=null){reponseLengthF.setText("");}
    if(promptText !=null){promptText.setText("");}
    if(memberNameF !=null){memberNameF.setText("");}
    if(additionalTokensF !=null){additionalTokensF.setText("");}
    if(displayArea!=null){displayArea.setText("");}
    indexField.setText("");
    
}
private void remMemberM(String memberName){
       int index = getIndex();
        if (index != -1) {
            try {
                AImodel c = aimodel.get(index);
                if (c instanceof ProPlan) {
                    ProPlan p = (ProPlan) c;
                    String memberop = p.removeTeamMember(memberName);
                    displayArea.append(memberop);
                }
                else {
                    displayArea.append("Not a ProPlan\n");
                }
                }
         catch(Exception e) {
            displayArea.append("Enter the name\n");
        }
    }
}
private void addMemberM(String memberName){
       int index = getIndex();
        if (index != -1) {
            try {
                AImodel c = aimodel.get(index);
                if (c instanceof ProPlan) {
                    ProPlan p = (ProPlan) c;
                    String memberop = p.addTeamMember(memberName);
                    displayArea.append(memberop);
                } else {
                    displayArea.append("Not a ProPlan\n");
                }

        } catch(Exception e) {
            displayArea.append("Enter the name\n");
        }
    }
}
//----------------------------------------------------------------------------
//method to buy tokens in personal plan
//-----------------------------------------------------------------------------
private void buyTokens(){
       int index = getIndex();
        if (index != -1) {
            try {
                additionalTokens=Integer.parseInt(additionalTokensF.getText().trim());
                AImodel c = aimodel.get(index);
                if (c instanceof PersonalPlan) {
                    PersonalPlan p = (PersonalPlan) c;
                    String tokenOp = p.purchaseToken(additionalTokens);
                    displayArea.append(tokenOp);
                } else {
                    displayArea.append("Not a Personal Plan\n");
                }

        } catch(Exception e) {
            displayArea.append("Enter the number of prompts you want to buy\n");
        }
    }
}
public void actionPerformed() 
    {
        //---------------------------------------------------------------------
        // Upcasting the child class
        //----------------------------------------------------------------------
        try 
        {
         modelName = modelNameF.getText().trim();
         price = Float.parseFloat(priceField.getText().trim());
         parameterCount=Integer.parseInt(parameterCountF.getText().trim());
         contextWindow=Integer.parseInt(contextWindowF.getText().trim());
         prompts.setVisible(true);
         promptText.setVisible(true);
         response.setVisible(true);
         reponseLengthF.setVisible(true);
         send.setVisible(true);
         
            AImodel a=null;
            if(subPlan.equals("pro")) 
            {
                slot=Integer.parseInt(memberSlotF.getText().trim());
                if(slot <= 0) {
                    JOptionPane.showMessageDialog(this, "Member slot must be greater than 0");
                    return;
                }
                memName=memberNameF.getText().trim();
                a=new ProPlan(modelName,price,parameterCount,contextWindow,slot);

            }
            else if(subPlan.equals("personal")) 
            {
                availableTokens=Integer.parseInt(propmtQuotaF.getText().trim());
                 if(availableTokens < 0) {
                    JOptionPane.showMessageDialog(this, "Token quota cannot be negative");
                    return;
                }
                //additionalTokens=Integer.parseInt(additionalTokensF.getText().trim());
                a=new PersonalPlan(modelName,price,parameterCount,contextWindow,availableTokens);
            }
            if(a!=null)
            {   
                aimodel.add(a);
                displayArea.append("Plan Added successfully\n");
            }
        } 
        catch(Exception ex) 
        {
            JOptionPane.showMessageDialog(this, "Enter value in all fields");
        }
    }
    //-------------------------------------------------------------------------------------------
    //this method helps to get the index
    //---------------------------------------------------------------------------------------------
    private int getIndex() 
    {
        int index = -1;

        try 
        {
            index = Integer.parseInt(indexField.getText().trim());

            if(index < 0 || index >= aimodel.size()) 
            {
                JOptionPane.showMessageDialog(this, "Index out of range!");
                index = -1;
            }
        } 
        catch(Exception ex) 
        {
            JOptionPane.showMessageDialog(this, "Enter only numbers");
        }

        return index;
    }
    
    //-----------------------------------------------------------------------------
    //making method to show info when submit button is clickd
     private void showInfo() 
    {
        int index=getIndex();
        if(index!=-1)
        {
            AImodel v=aimodel.get(index);
            displayArea.append(v.display()+"\n");
        }

    }
    //--------------------------------------------------------------------------------------------
    //checking the subscription type using instance of
    //--------------------------------------------------------------------------------------------
     private void checkSubType() 
    {
        int index=getIndex();
        if(index!=-1){
            AImodel b=aimodel.get(index);
            if(b instanceof ProPlan){
                displayArea.append("This is a Pro Plan\n");
            }
            else if(b instanceof PersonalPlan)
            {
                displayArea.append("This is a Personal Plan\n");
            }
            else{
                displayArea.append("unkown plan\n");
            }
        } 
    }
    //---------------------------------------------------------------------------
    //display all the plans
    //-------------------------------------------------------------------------------
    private void displayAllPlan() 
    {

        if(aimodel.isEmpty())
        {
            displayArea.append("No plan avialable");
            return;
        } 
        for(int i=0;i<aimodel.size();i++)
        {
            displayArea.append("\nIndex="+i+":"+ aimodel.get(i).display()+"\n");
        }
    }

public static void main(String[] args){
    //----------------------------------------------------------------------------------
    //making the gui Thread safe
    //------------------------------------------------------------------
SwingUtilities.invokeLater(() -> new SubscriptionGUI().setVisible(true));
}}

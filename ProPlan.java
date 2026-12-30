
public class ProPlan extends AImodel
{   //attributes for proplan
    private int slot;
    //constructor
    public ProPlan(String modelName,float price, int parameterCount, int contextWindow,int slot)
    {
        super(modelName,price,parameterCount,contextWindow);
        this.slot=slot;
    }
    //getter method for slot
    public int getSlot(){
        return slot;
    }
    //mthod for adding team member
    public String addTeamMember(String memberName)
    {
        if(slot>0)
        {    
            slot--;
            return "the team member " + memberName + "has been added"+
            "\n Remaining slot: "+slot;
           
        }
        else{
            return "Error couldnt add team members, insufficient slot";
        }
    }
    //method for removing team members
     public String removeTeamMember(String memberName)
    {  
            slot++;
            return "the team member has been removed"+
            "\n Remaining slot: "+slot;
           
    }
    @Override
public String prompt(String promptText, int expectedOutputTokens) {

    try {
        
        int totalTokens = calculateTotalToken(promptText, expectedOutputTokens);

        

        return "Prompt: " + promptText +
               "\nTokens used: " + totalTokens +
               "\nPro Plan: Unlimited access";

    } catch (IllegalArgumentException e) {
        return e.getMessage();
    }
}
   @Override
public String display() {

return "\nThe model name is: "+getModelName()+
"\nThe context window size is: " + getContextWindow()+"tokens"+
"\nThe price is: Rs. "+ getPrice()+
"\nThe parameter count is: " +getParameterCount() + "B"+ 
"\nThe remainiing slot is:"+slot;

}
}
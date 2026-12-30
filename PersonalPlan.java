import java.util.*;


public class PersonalPlan extends AImodel
{   
    //attributes for perosonal plan
    private int availableTokens;
    //constructor
    public PersonalPlan(String modelName,float price, int parameterCount, int contextWindow,int availableTokens)
    {
        super(modelName,price,parameterCount,contextWindow);
        this.availableTokens=availableTokens;
    }
    // getter method for monthly prompts
    public int getAvailableTokens(){
        return availableTokens; 
    }
    //mehtod for purchasing token
    public String purchaseToken (int additionalTokens ){
        if (availableTokens<=0){
            return "Enter positive value or  upgrade to the pro plan";
        }
        else{
        availableTokens=availableTokens+additionalTokens;
        return "Tokens purchased succesfully  "+
               "\n Total tokens:"+availableTokens;
    }}
    //method for prompt
    @Override
    public String prompt(String promptText, int expectedOutputTokens) {
    try {
        
        int totalTokens = calculateTotalToken(promptText, expectedOutputTokens);

        
        if (totalTokens > availableTokens) {
            return "Not enough tokens availableRequired: " + totalTokens + 
                       ", Available: " + availableTokens;
        }


        availableTokens -= totalTokens;

        
        return "Prompt: " + promptText +
               "\nTokens used: " + totalTokens +
               "\nRemaining tokens: " + availableTokens;

    } catch (IllegalArgumentException e) {
        return e.getMessage();
    }
}

   
@Override
public String display() {

return "\nThe model name is: "+getModelName()+
"\nThe context window size is: " + getContextWindow()+"tokens"+
"\nThe price is: Rs. "+ getPrice()+
"\nThe parameter count is: " +getParameterCount() + "B" +
"\nThe remaining prompts are: " + availableTokens+"per month";

}
}
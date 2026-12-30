
abstract class AImodel
{   //attributes for ai model
    private String modelName;
    private float price;
    private int parameterCount;
    private int contextWindow;
    //constructor
    public AImodel(String modelName, float price, int parameterCount, int contextWindow)
    {
        this.modelName=modelName;
        this.price=price;
        this.parameterCount=parameterCount;
        this.contextWindow=contextWindow;
    }
    // getter method for modelname
    public String getModelName(){
        return modelName;
    }
    // getter method for price
    public float getPrice(){
        return price;
    }
    // getter method for parameter count
    public int getParameterCount(){
        return parameterCount;
    }
    // getter method for context window
    public int getContextWindow(){
        return contextWindow;
    }
    public int calculateTotalToken(String promptText, int expectedOutputTokens) {

    if (promptText == null || promptText.trim().isEmpty()) {
        throw new IllegalArgumentException("Prompt text cannot be empty");
    }

    // Simple token calculation 
    int inputTokens = promptText.trim().split("\\s+").length;

    int totalTokens = inputTokens + expectedOutputTokens;

    if (totalTokens > contextWindow) {
        throw new IllegalArgumentException(
            "Total tokens exceed context window limit (" + contextWindow + ")"
        );
    }

    return totalTokens;
}
    public abstract String display();
     public abstract String prompt(String promptText, int expectedOutputTokens);
}
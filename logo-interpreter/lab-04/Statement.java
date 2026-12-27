public class Statement {

    //Attributes
    private String word;
    private int param;

    //Constructor
    public Statement (String word, int param) {
        this.word = word;
        this.param = param;
    }

    //Methods Getters
    public String getWord() {
        return this.word;
    }

    public int getParam() {
        return this.param;
    }

    //Methods
    public String toString() {
        return "Statement: " + word + ", with parameter " + param + ".";
    }
}

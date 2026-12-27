public class Instruction{
    
    //Attributes
    private String word;
    private int lb;
    private int ub;

    //Constructor
    public Instruction(String word, int lb, int ub){
        this.word = word;
        this.lb = lb;
        this.ub = ub;
    }
    
    //per a la instrucció END, en la que no calen paràmetres.
    public Instruction(String word){
        this.word = word;
        this.lb = Integer.MIN_VALUE;
        this.ub = Integer.MAX_VALUE;
    }

    //Methods Getters
    public String getWord(){
        return word;
    }

    //Methods
    public boolean isLegal(int p){
        if(p >= lb && p <= ub){
            return true;
        }
        else {
            return false;
        }
    }

    public String toString(){
        return "Instruction: " + word + " with range [" + lb + ", " + ub + "]";
    }
}

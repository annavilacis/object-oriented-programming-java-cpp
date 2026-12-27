public class TurtleInstruction extends Instruction{
    //Constructor
    public TurtleInstruction(String word, int lb, int ub){
        super(word, lb, ub);    //truca el constructor de la superclasse
    }
    
    //Mètode apply
    public void apply(int parameter){
        System.out.println("Instruction: " + word + ", Parameter: " + parameter);
    }

    @Override
    public String toString() {
        return "TurtleInstruction: " + word + " with range [" + lb + ", " + ub + "].";
    }

}

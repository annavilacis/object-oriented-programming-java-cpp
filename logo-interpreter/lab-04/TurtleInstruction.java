public abstract class TurtleInstruction extends Instruction{
    //Constructor
    public TurtleInstruction(String word, int lb, int ub){
        super(word, lb, ub);    //truca el constructor de la superclasse
    }
    
    //Mètode apply
    public abstract void apply(Turtle turtle, Logo logo, int parameter);

    @Override
    public String toString() {
        return "TurtleInstruction: " + word + " with range [" + lb + ", " + ub + "].";
    }

}

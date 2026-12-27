import java.util.HashMap;

public class Logo {

    //Attributes
    private Turtle turtle;
    private HashMap <String, Instruction> ins;
    
    //mètode privat per tal de inicialitzar les diferents instruccions.
    private void iniciInstructions() {
        ins.put("PEN", new TurtleInstruction("PEN", Integer.MIN_VALUE, Integer.MAX_VALUE));
        ins.put("FWD", new TurtleInstruction("FWD", 1, 500));
        ins.put("ROT", new TurtleInstruction("ROT", 1, 360));
        ins.put("REP", new Instruction("REP", 1, 100));
        ins.put("END", new Instruction("END"));
    }

    //Constructor
    public Logo() {
        this.ins = new HashMap<>();
        iniciInstructions();
        this.turtle = new Turtle(1, 0, 0, 0);
    }

    //Methods Getters
    public Instruction getInstruction(String n) {
        return ins.get(n);
    }

    //Method addFunction
    public void addFunction(String name, String[] program){
        Function newFunction = new Function(name, program);  //creem una instància de Function
        ins.put(name, newFunction);     //afegim la funció al diccionari
    }
}

import java.util.HashMap;

public class Logo {

    //Attributes
    private Turtle turtle;
    private HashMap <String, Instruction> ins;
    
    //mètode privat per tal de inicialitzar les diferents instruccions.
    private void iniciInstructions() {
        ins.put("PEN", new Instruction("PEN"));
        ins.put("FWD", new Instruction("FWD", 1, 500));
        ins.put("ROT", new Instruction("ROT", 1, 360));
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
}

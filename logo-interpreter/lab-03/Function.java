public class Function extends Instruction{
    private String[] program;

    //Constructor
    public Function(String word, String[] program){
        super(word);    //truca al costructor de la superclasse
        this.program = program;
    }

    //Mètode apply
    public void apply(){
        System.out.println("Function: " + word);
    }

    //Getter per recuperar program
    public String[] getProgram(){
        return program;
    }

    @Override
    public String toString(){
        return "Function: " + word;
    }
}

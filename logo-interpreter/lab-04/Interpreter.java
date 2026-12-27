public class Interpreter {

    // Atributs
    private Logo logo;                 // accedir a la classe logo
    private String[] program;          // programa que s'executarà
    private int currentLine;           // linia actual en el programa
    private int loopCounter;           // contador (bucle)

    // Constructor
    public Interpreter(Logo logo, String[] program) {
        this.logo = logo;
        this.program = program;
        this.currentLine = 0;
        this.loopCounter = 0;
    }

    // Mètode run per executar el programa
    public void run() {
        while (currentLine < program.length) {
            String instructionName = program[currentLine];
            Instruction instruction = logo.getInstruction(instructionName);

            if (instruction == null) {
                throw new IllegalArgumentException("Invalid instruction: " + instructionName);
            }

            // processar REP 
            if (instructionName.equals("REP")) {
                procRep();
            }
            // processar END 
            else if (instructionName.equals("END")) {
                procEnd();
            }
            // execute TurtleInstruction
            else if (instruction instanceof TurtleInstruction) {
                executeTurtleInstruction((TurtleInstruction) instruction);
            }
            // execute Function
            else if (instruction instanceof Function) {
                executeFunction((Function) instruction);
            } else {
                throw new IllegalArgumentException("Tipus d'instrucció desconegut: " + instructionName);
            }

            currentLine++;
        }
    }

    // REP instruction
    private void procRep() {
        int repeatCount = Integer.parseInt(program[++currentLine]);

        if (repeatCount < 1) {
            throw new IllegalArgumentException("Recompte de repeticions no vàlid a REP: " + repeatCount);
        }
        
        loopCounter = repeatCount;
        currentLine++;
    }

    // END instruction
    private void procEnd() {
        if (loopCounter > 1) {
            loopCounter--;
            int repIndex = matchingRep();
            currentLine = repIndex;
        }
    }

    // executar la instrucció TurtleInstruction
    private void executeTurtleInstruction(TurtleInstruction instruction) {
        int parameter = Integer.parseInt(program[++currentLine]);
        instruction.apply(logo.getTurtle(), logo, parameter); 
    }

    // executar trucada de Function
    private void executeFunction(Function function) {
        String[] functionProgram = function.getProgram(); // Function emmagatzema el seu programa
        Interpreter functionInterpreter = new Interpreter(logo, functionProgram);

        functionInterpreter.run();
    }

    // Mètode per trobar el REP que coincideixi amb END actual
    private int matchingRep() {
        int endCount = 1;
        for (int i = currentLine - 1; i >= 0; i--) {
            if (program[i].equals("END")) {
                endCount++;
            } else if (program[i].equals("REP")) {
                endCount--;
                if (endCount == 0) {
                    return i;
                }
            }
        }
        throw new IllegalStateException("No s'ha trobat cap REP que coincideixi amb END.");
    }
}

public class TestLogo {
    public static void main(String[] args) {
        System.out.println("Provant Instruction i TurtleInstruction:");

        // Prova TurtleInstruction
        TurtleInstruction pen = new TurtleInstruction("PEN", 0, 1);
        System.out.println(pen);
        pen.apply(1);

        TurtleInstruction fwd = new TurtleInstruction("FWD", 1, 500);
        System.out.println(fwd);
        fwd.apply(100);

        TurtleInstruction rot = new TurtleInstruction("ROT", 1, 360);
        System.out.println(rot);
        rot.apply(90);

        System.out.println("\nProvant Function class:");

        // Prova Function class
        String[] squareProgram = {
            "PEN", "1",
            "FWD", "100",
            "ROT", "90",
            "FWD", "100",
            "ROT", "90",
            "FWD", "100",
            "ROT", "90",
            "FWD", "100",
            "ROT", "90",
            "PEN", "0"
        };
        Function squareFunction = new Function("SQR", squareProgram);
        System.out.println(squareFunction);

        // Prova Logo class
        System.out.println("\nProvant la classe Logo:");
        Logo logo = new Logo();

        // Add function
        logo.addFunction("SQR", squareProgram);
        System.out.println("Funcio SQR afegida a Logo dictionary.");
        Instruction retrievedFunction = logo.getInstruction("SQR");
        System.out.println("Retrieved function: " + retrievedFunction);

        // afegeix turtle instructions
        System.out.println("\nAfegint turtle instructions a Logo dictionary...");
        Instruction retrievedFwd = logo.getInstruction("FWD");
        Instruction retrievedRot = logo.getInstruction("ROT");
        System.out.println("Retrieved FWD instruction: " + retrievedFwd);
        System.out.println("Retrieved ROT instruction: " + retrievedRot);

        System.out.println("\nProvant la classe Interpreter:");

        // Crea un nou programa
        Program testProgram = new Program();
        testProgram.addStatement("PEN", 1);
        testProgram.addStatement("FWD", 200);
        testProgram.addStatement("ROT", 90);
        testProgram.addStatement("SQR"); 
        testProgram.addStatement("PEN", 0);

        // Validate the program
        Validator validator = new Validator(logo);
        System.out.println("Validant el programa...");
        for (int i = 0; i < testProgram.getSize(); i++) {
            Statement s = testProgram.getStatement(i);
            validator.printError(s);
        }

        // executa el programa utilitzant Interpreter
        System.out.println("\nExecutant el programa:");
        Interpreter interpreter = new Interpreter(logo, squareProgram);
        interpreter.run();
    }
}


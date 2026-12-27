public class TestLogo {
    public static void main(String[] args) {
        System.out.println("Testing Instruction and Turtle classes:");

        //prova de la instrucció PEN.
        Instruction pen = new Instruction("PEN", 1, 1);
        System.out.println(pen);
        System.out.println("Is PEN legal? " + pen.isLegal(0));
        System.out.println("Is PEN legal? " + pen.isLegal(1));

        //prova de la instrucció FWD, amb un rang [1, 500].
        Instruction fwd = new Instruction("FWD", 1, 500);
        System.out.println(fwd);
        System.out.println("Is 2 legal for FWD? " + fwd.isLegal(2));
        System.out.println("Is 501 legal for FWD? " + fwd.isLegal(501));

        //prova de la instrucció ROT, amb un rang [1, 360].
        Instruction rot = new Instruction("ROT", 1, 360);
        System.out.println(rot);
        System.out.println("Is 2 legal for ROT? " + rot.isLegal(2));
        System.out.println("Is 362 legal for ROT? " + rot.isLegal(362));

        //prova de la instrucció REP, amb un rang [1, 100].
        Instruction rep = new Instruction("REP", 1, 100);
        System.out.println(rep);
        System.out.println("Is 2 legal for REP? " + rep.isLegal(2));
        System.out.println("Is 101 legal for REP? " + rep.isLegal(101));

        //prova de la instrucció END.
        Instruction end = new Instruction("END");
        System.out.println(end);
        System.out.println("Is END legal? " + end.isLegal(0));
        
        
        //inicialitzció de la tortuga.
        Turtle turtle = new Turtle(0, 0, 0, 0);
        
        //prova dels paràmetres inicials de la tortuga.
        System.out.println("Inicial state " + turtle);

        //activació del llapis.
        turtle.setPen(1);

        //moviment de la tortuga en 100.
        turtle.moveFwd(100);
        System.out.println("Turtle has made 100 steps: " + turtle);

        //rotació de la tortuga 60 graus.
        turtle.rotate(60);
        System.out.println("Turtle has rotate 60 degrees: " + turtle);

        //moviment de la tortuga en 50, tenint en compte la rotació.
        turtle.moveFwd(50);
        System.out.println("Turtle has made 50 steps: " + turtle);

        //estat final de la tortuga.
        System.out.println("Final state " + turtle);

        //desactivació del llapis.
        turtle.setPen(0);

        //creació de noves instàncies de Logo, Validator i Program
        Logo logo = new Logo();

        Validator validator = new Validator(logo);

        Program program = new Program();

        //creem nous statements per a comprovar la seva efectivitat.
        program.addStatement("PEN");
        program.addStatement("FWD", 100);
        program.addStatement("GIR", 360); //aquest statement és invalid ja que no existeix.
        program.addStatement("REP", 101);
        program.addStatement("END");
        program.addStatement("END"); //aquest statement és invàlid ja que apareixen dos ends seguits.

        //amb Validator class, comprovem els statements afagits, n'hi ha 2 que haurien de tenir error.
        System.out.println("Validating the instructions: ");
        for (int i = 0; i < program.getSize(); i++) {
            Statement s = program.getStatement(i);
            validator.printError(s);
        }

    }
}

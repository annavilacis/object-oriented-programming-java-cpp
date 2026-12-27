public class Validator {
    private Logo logo;

    // Constructor
    public Validator(Logo l) {
        this.logo = l;
    }

    //Methods
    public int errorCode(Statement s) {
        Instruction i = logo.getInstruction(s.getWord());
        if (i == null) {
            return 1;
        }

        if (!i.isLegal(s.getParam())) {
            return 2; 
        }

        else {
            return 0; 
        }
    }

    public void printError(Statement s) {
        int c = errorCode(s);
        if (c == 1) {
            System.out.println("The statement is invalid.");
        } 
        else if (c == 2) {
            System.out.println("The parameter '" + s.getParam() + "' out of range for statement.");
        } 
        else if (c == 0) {
            System.out.println("The statement is valid.");
        }
    }

    public int errorCode(Program p) {
        int n = 0;
        for (int i = 0; i < p.getSize(); i++) {
            Statement s = p.getStatement(i);
            String w = s.getWord();
            int c = errorCode(s);
            if (c != 0) {
                return -1;
            }

            if (w.equals("REP")) {
                n++;
            }

            else if (w.equals("END")) {
                n--;
            }
        }

        if (n!= 0) {
            return 1; 
        }

        else {
            return 0;
        }
    }

    public void printError(Program p) {
        int c = errorCode(p);
        if (c == -1) {
            System.out.println("El programa conté almenys una declaració no vàlida.");
        } 
        else if (c == 1) {
            System.out.println("El programa conté loops desequilibrats (no coincideix REP/END).");
        } 
        else {
            System.out.println("El program és vàlid.");
        }
    }
}

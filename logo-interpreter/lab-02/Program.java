import java.util.ArrayList;

public class Program {

    //Attributes
    private ArrayList<Statement> body;

    //Constructor
    public Program() {
        this.body = new ArrayList<Statement>();
    }

    //Methods
    public void addStatement(String w, int p) {
        Statement s = new Statement(w, p);
        body.add(s);
    }

    public void addStatement(String w) {
        Statement s = new Statement(w, 0);
        body.add(s);
    }

    //Methods Getters
    public int getSize() {
        return body.size();
    }

    public Statement getStatement(int line) {
        return body.get(line);
    }
    
}

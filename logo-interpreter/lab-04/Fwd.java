public class Fwd extends TurtleInstruction {

    public Fwd(String word, int lb, int ub) {
        super(word, lb, ub);
    }

    @Override
    public void apply(Turtle turtle, Logo logo, int parameter) {
        int oldX = turtle.getX();
        int oldY = turtle.getY();

        turtle.moveFwd(parameter);

        if (turtle.getPen() == 1) { 
            logo.addSegment(oldX, oldY, turtle.getX(), turtle.getY());
        }
    }
}

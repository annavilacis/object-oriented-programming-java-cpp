public class Pen extends TurtleInstruction {

    public Pen(String word, int lb, int ub) {
        super(word, lb, ub);
    }

    @Override
    public void apply(Turtle turtle, Logo logo, int parameter) {
        turtle.setPen(parameter);
    }
}

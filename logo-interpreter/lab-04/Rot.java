public class Rot extends TurtleInstruction {

    public Rot(String word, int lb, int ub) {
        super(word, lb, ub);
    }

    @Override
    public void apply(Turtle turtle, Logo logo, int parameter) {
        turtle.rotate(parameter);
    }
}

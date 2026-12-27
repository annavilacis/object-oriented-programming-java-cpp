import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JPanel;

public class Logo extends JPanel {
    private Turtle turtle;
    private ArrayList<Segment> segments;
    private Map<String, Instruction> instructions;

    public Logo() {
        this.segments = new ArrayList<>();
        this.turtle = new Turtle(1, 500, 500, 0); 
        setPreferredSize(new Dimension(1000, 1000));
        setBackground(new Color(255, 255, 255));

        this.instructions = new HashMap<>();
        initializeInstruction();
    }

    private void initializeInstruction(){
        instructions.put("FWD", new Fwd("FWD", 1, 500));
        instructions.put("ROT", new Rot("ROT", 1, 360));
        instructions.put("PEN", new Pen("PEN", 0, 1));

        // REP i END són estructures de control controlades per Interpreter
        instructions.put("REP", null);
        instructions.put("END", null);
    }

    public Instruction getInstruction(String name) {
        return instructions.get(name); 
    }

    public void addFunction(String name, Function function) {
        instructions.put(name, function);
    }

    public void addSegment(int x1, int y1, int x2, int y2) {
        segments.add(new Segment(x1, y1, x2, y2));
    }

    public Turtle getTurtle() {
        return turtle;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // Dibuixar segments
        for (Segment segment : segments) {
            segment.paint(g);
        }

        // Dibuixar tortuga
        drawTurtle(g);
    }

    private void drawTurtle(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLUE);

        int x = turtle.getX();
        int y = turtle.getY();
        int angle = turtle.getAngle();

        // Turtle triangle points
        int[] xPoints = {
            x + (int) (20 * Math.cos(Math.toRadians(angle))),
            x + (int) (10 * Math.cos(Math.toRadians(angle + 120))),
            x + (int) (10 * Math.cos(Math.toRadians(angle - 120)))
        };
        int[] yPoints = {
            y + (int) (20 * Math.sin(Math.toRadians(angle))),
            y + (int) (10 * Math.sin(Math.toRadians(angle + 120))),
            y + (int) (10 * Math.sin(Math.toRadians(angle - 120)))
        };

        g2.fillPolygon(xPoints, yPoints, 3);
    }
}
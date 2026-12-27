public class Turtle {
    
    //Attributes
    private int pen;
    private int xPosition;
    private int yPosition;
    private int currAngle;

    //Constructor
    public Turtle(int pen, int xPosition, int yPosition, int currAngle){
        this.pen = pen;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.currAngle = currAngle;
    }

    //Methods Getters
    public int getPen() {
        return pen;
    }

    public int getX() {
        return xPosition;
    }

    public int getY() {
        return yPosition;
    }

    public int getAngle() {
        return currAngle;
    }

    //Methonds Setters
    public void setPen(int p) {
        if (p == 0) {
            System.out.println("The pen is desactivated.");
        }
        if (p == 1) {
            System.out.println("The pen is activated.");
        }
        pen = p;
    }

    //Methods
    public void moveFwd(int dist) {
        double angleRadians = (int)Math.toRadians(currAngle);
        xPosition = xPosition + (int)(dist*Math.cos(angleRadians));
        yPosition = yPosition + (int)(dist*Math.sin(angleRadians));
    }

    public void rotate(int deg) {
        currAngle = (currAngle + deg) % 360;
        if (currAngle < 0) {
            currAngle += 360;
        }
    }

    public String toString(){
        return "Turtle: " + pen + " with position [ x: " + xPosition + ", y: " + yPosition + " ] and an angle of " + currAngle + " degrees. ";
    }
    
}

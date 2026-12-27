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
    public void setPen(int p){
        pen = p;
    }

    

    //Methods
    public void moveFwd(int dist) {
        xPosition += (int) (dist * Math.cos(Math.toRadians(currAngle)));
        yPosition += (int) (dist * Math.sin(Math.toRadians(currAngle)));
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

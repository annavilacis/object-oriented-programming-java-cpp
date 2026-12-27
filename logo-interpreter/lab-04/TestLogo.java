import javax.swing.JFrame;

public class TestLogo {
    public static void main(String[] args) {
        Logo logo = new Logo();

        // Dibuixar rodona
        int centerX = 500;
        int centerY = 500;
        int radius = 100;
        for (int i = 0; i < 360; i += 10) {
            double angle1 = Math.toRadians(i);
            double angle2 = Math.toRadians(i + 10);
            int x1 = centerX + (int) (radius * Math.cos(angle1));
            int y1 = centerY + (int) (radius * Math.sin(angle1));
            int x2 = centerX + (int) (radius * Math.cos(angle2));
            int y2 = centerY + (int) (radius * Math.sin(angle2));
            logo.addSegment(x1, y1, x2, y2);
        }

        // Ull esquerre
        logo.addSegment(470, 470, 475, 470);
        logo.addSegment(475, 470, 475, 475);
        logo.addSegment(475, 475, 470, 475);
        logo.addSegment(470, 475, 470, 470);

        // Ull dret
        logo.addSegment(525, 470, 530, 470);
        logo.addSegment(530, 470, 530, 475);
        logo.addSegment(530, 475, 525, 475);
        logo.addSegment(525, 475, 525, 470);

        // Boca (arc)
        for (int i = 200; i <= 340; i += 10) {
            double angle1 = Math.toRadians(i);
            double angle2 = Math.toRadians(i + 10);
            int x1 = centerX + (int) (60 * Math.cos(angle1));
            int y1 = centerY - (int) (60 * Math.sin(angle1)); 
            int x2 = centerX + (int) (60 * Math.cos(angle2));
            int y2 = centerY - (int) (60 * Math.sin(angle2)); 
            logo.addSegment(x1, y1, x2, y2);
        }

        // Mostrar element Logo
        JFrame frame = new JFrame();
        frame.setContentPane(logo);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
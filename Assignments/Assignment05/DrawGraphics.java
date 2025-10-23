import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Collections;

public class DrawGraphics {
    BouncingBox box1;
    BouncingBox box2;
    BouncingBox box3;
    ArrayList<BouncingBox> boxes  = new ArrayList<BouncingBox>();
    
    /** Initializes this class for drawing. */
    public DrawGraphics() {
        box1 = new BouncingBox(200, 50, Color.DARK_GRAY);
        box2 = new BouncingBox(100, 150, Color.CYAN);
        box3 = new BouncingBox(50, 100, Color.GREEN);

        Collections.addAll(boxes, box1, box2, box3);
        for(int i = 0; i < boxes.size(); i++) {
            boxes.get(i).setMovementVector(i+1, i);
        }
    }

    /** Draw the contents of the window on surface. Called 20 times per second. */
    public void draw(Graphics surface) {
        surface.drawLine(50, 50, 250, 250);
        surface.drawOval(50, 150, 50, 20);

        int[] xPoints = {140, 200, 200, 200, 120};
        int[] yPoints = {140, 180, 200, 205, 220};
        surface.drawPolygon(xPoints, yPoints , 5);

        surface.setColor(Color.BLUE);
        surface.fill3DRect(150, 60, 30, 55, true);

        // box1.draw(surface);
        for(BouncingBox box : boxes) {
            box.draw(surface);
        }
            
    }
}
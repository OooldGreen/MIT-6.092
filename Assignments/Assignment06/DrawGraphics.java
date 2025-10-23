import java.awt.Color;
import java.awt.Graphics;
// import java.lang.reflect.Array;
import java.util.ArrayList;
// import java.util.Collections;

public class DrawGraphics {
    ArrayList<Bouncer> boxes = new ArrayList<>();
    ArrayList<Mover> movers = new ArrayList<>();

    /** Initializes this class for drawing. */
    public DrawGraphics() {
        Rectangle box1 = new Rectangle(15, 20, Color.RED);
        Rectangle box2 = new Rectangle(20, 20, Color.CYAN);
        Oval box3 = new Oval(40, 20, Color.GREEN);
        Oval box4 = new Oval(40, 20, Color.BLUE);
        movers.add(new Bouncer(100, 170, box1));
        movers.add(new Bouncer(100, 170, box3));
        movers.add(new StraightMover(100, 170, box2));
        movers.add(new StraightMover(100, 170, box4));

        for(int i = 0; i < movers.size(); i++) {
            Mover tmp = movers.get(i);
            tmp.setMovementVector(i,1);
        }
    }
    /** Draw the contents of the window on surface. */
    public void draw(Graphics surface) { 
        // for(Bouncer box: boxes) {
        //     box.draw(surface);
        // }
        for(Mover mover : movers) {
            mover.draw(surface);
        }
    }
} 
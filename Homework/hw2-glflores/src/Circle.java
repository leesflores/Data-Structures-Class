import bridges.base.Color;
import bridges.base.ColorGrid;
// this code derived from https://www.geeksforgeeks.org/mid-point-circle-drawing-algorithm/

public class Circle extends Mark {

    int r;
    int x_centre;
    int y_centre;


    public Circle(int radius, int x, int y, Color c) {
        r = radius;
        x_centre = x;
        y_centre = y;
        color = c;
    }

    @Override
    public void draw(ColorGrid cg) {
        int x = r, y = 0;

        // Printing the initial point
        // on the axes after translation
        cg.set(y + y_centre,x + x_centre,color);
        //System.out.print("(" + (x + x_centre) + ", " + (y + y_centre) + ")");

        // When radius is zero only a single
        // point will be printed
        if (r > 0) {

            cg.set(-y + y_centre,x + x_centre,color);
            //System.out.print("(" + (x + x_centre) + ", " + (-y + y_centre) + ")");

            cg.set(x + y_centre,y + x_centre,color);
            //System.out.print("(" + (y + x_centre) + ", " + (x + y_centre) + ")");

            cg.set(x + y_centre,-y + x_centre,color);
            //System.out.println("(" + (-y + x_centre) + ", " + (x + y_centre) + ")");
        }

        // Initialising the value of P
        int P = 1 - r;
        while (x > y) {

            y++;

            // Mid-point is inside or on the perimeter
            if (P <= 0)
                P = P + 2 * y + 1;

                // Mid-point is outside the perimeter
            else {
                x--;
                P = P + 2 * y - 2 * x + 1;
            }

            // All the perimeter points have already
            // been printed
            if (x < y)
                break;

            // Printing the generated point and its
            // reflection in the other octants after
            // translation

            cg.set(y + y_centre,x + x_centre,color);
            //System.out.print("(" + (x + x_centre) + ", " + (y + y_centre) + ")");

            cg.set(y + y_centre,-x + x_centre,color);
            //System.out.print("(" + (-x + x_centre) + ", " + (y + y_centre) + ")");

            cg.set(-y + y_centre,x + x_centre,color);
            //System.out.print("(" + (x + x_centre) + ", " + (-y + y_centre) + ")");

            cg.set(-y + y_centre,-x + x_centre,color);
            //System.out.println("(" + (-x + x_centre) + ", " + (-y + y_centre) + ")");

            // If the generated point is on the
            // line x = y then the perimeter points
            // have already been printed
            if (x != y) {

                cg.set(x + y_centre,y + x_centre,color);
                //System.out.print("(" + (y + x_centre) + ", " + (x + y_centre) + ")");

                cg.set(x + y_centre,-y + x_centre,color);
                //System.out.print("(" + (-y + x_centre) + ", " + (x + y_centre) + ")");

                cg.set(-x + y_centre,y + x_centre,color);
                //System.out.print("(" + (y + x_centre) + ", " + (-x + y_centre) + ")");

                cg.set(-x + y_centre,-y + x_centre,color);
                //System.out.println("(" + (-y + x_centre) + ", " + (-x + y_centre) +")");
            }
        }
    }
}

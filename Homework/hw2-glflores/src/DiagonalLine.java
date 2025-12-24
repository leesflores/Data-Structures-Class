import bridges.base.Color;
import bridges.base.ColorGrid;
// this code derived from https://www.geeksforgeeks.org/bresenhams-line-generation-algorithm/

public class DiagonalLine extends Mark {

    int x1, y1, x2, y2;

    int dx;
    int dy;
    int decide;



    public DiagonalLine(int X1, int Y1, int X2, int Y2, Color c) {
        x1 = X1;
        y1 = Y1;
        x2 = X2;
        y2 = Y2;
        color = c;
    }

    @Override
    public void draw(ColorGrid cg) {
        dx = Math.abs(x2 - x1);
        dy = Math.abs(y2 - y1);

        if (dx > dy) {
            decide = 0;
        }
        else {
            decide = 1;
        }

        // pk is initial decision making parameter
        // Note:x1&y1,x2&y2, dx&dy values are interchanged
        // and passed in plotPixel function so
        // it can handle both cases when m>1 & m<1
        int pk = 2 * dy - dx;
        for (int i = 0; i <= dx; i++) {
            cg.set(y1,x1,color);
            //System.out.println(x1 + "," + y1 + "\n");
            // checking either to decrement or increment the
            // value if we have to plot from (0,100) to
            // (100,0)
            if (x1 < x2)
                x1++;
            else
                x1--;
            if (pk < 0) {
                // decision value will decide to plot
                // either  x1 or y1 in x's position
                if (decide == 0) {
                    pk = pk + 2 * dy;
                }
                else
                    pk = pk + 2 * dy;
            }
            else {
                if (y1 < y2)
                    y1++;
                else
                    y1--;
                pk = pk + 2 * dy - 2 * dx;
            }
        }
    }
}

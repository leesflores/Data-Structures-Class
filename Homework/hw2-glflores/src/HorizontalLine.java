import bridges.base.Color;
import bridges.base.ColorGrid;

public class HorizontalLine extends Mark {

    // instance variables
    private int x_start;
    private int x_end;
    private int y_coordinate;

    public HorizontalLine(int start, int end, int y, Color c) {
        x_start = start;
        x_end = end;
        y_coordinate = y;
        color = c;
    }

    @Override
    public void draw(ColorGrid cg) {
        for(int i = 0; i <= x_end-x_start; i++) {
            Point point = new Point(x_start+i,y_coordinate,color);
            point.draw(cg);
        }
    }
}

import bridges.base.Color;
import bridges.base.ColorGrid;

public class VerticalLine extends Mark {

    private int y_start;
    private int y_end;
    private int x_coordinate;


    public VerticalLine(int start, int end, int x, Color c) {
        y_start = start;
        y_end = end;
        x_coordinate = x;
        color = c;
    }

    @Override
    public void draw(ColorGrid cg) {
        for(int i = 0; i <= y_end-y_start; i++) {
            Point point = new Point(x_coordinate,y_start+i,color);
            point.draw(cg);
        }
    }
}

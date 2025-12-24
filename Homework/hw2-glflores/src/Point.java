import bridges.base.Color;
import bridges.base.ColorGrid;

public class Point extends Mark {

    // instance variables
    private int x_coordinate;
    private int y_coordinate;

    public Point(int x, int y, Color c) {
        x_coordinate = x;
        y_coordinate = y;
        color = c;
    }
    @Override
    public void draw(ColorGrid cg) {
        cg.set(y_coordinate, x_coordinate, color);
    }
}

import bridges.base.ColorGrid;
import bridges.base.Color;

public abstract class Mark {
    // this is protected (rather than private) so that
    // subclasses of Mark can access it
    protected Color color;

    /*
    Returns true if and only if the given Color
    is the same as this Mark's Color. Two Colors
    are considered the same if their Red, Green,
    Blue, and Alpha components are equal.
    c: the Color to check against
     */
    public boolean isColor(Color c) {
        return (c.getRed()==color.getRed() &&
                c.getBlue()==color.getBlue() &&
                c.getGreen()==color.getGreen() &&
                c.getAlpha()==color.getAlpha());
    }

    /*
    Draws this Mark onto the given ColorGrid
    cg: the ColorGrid to draw onto
     */
    public abstract void draw(ColorGrid cg);
}

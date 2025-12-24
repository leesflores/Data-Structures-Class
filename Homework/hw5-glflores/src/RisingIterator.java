import java.util.Iterator;
import java.util.NoSuchElementException;

// Problem#2
// Constructor takes an iterator.
// Returns increasing elements, always starting with the first element.

// Notes
// Reference: midterm2_fa18_soln




public class RisingIterator implements Iterator<Integer> {
    private Iterator<Integer> fromIter;
    private Integer next;
    private Integer min;

    public RisingIterator(Iterator<Integer> input) {
       fromIter = input;
       next = Integer.MIN_VALUE;
       min = Integer.MIN_VALUE +1;
       fixInvariant();
   }

   private void fixInvariant() {
        while (fromIter.hasNext() && next < min) {
            next = fromIter.next();
        }
   }

    @Override
    public boolean hasNext() { return next > min; }


    @Override
    public Integer next() {
        if (!this.hasNext()) throw new NoSuchElementException();
        Integer temp = next;
        min = next + 1; // to make fixInvariant() loop run
        fixInvariant();
        return temp;
    }
}

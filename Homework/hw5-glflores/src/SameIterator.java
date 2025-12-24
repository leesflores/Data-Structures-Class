import java.util.Iterator;
import java.util.NoSuchElementException;

// Notes
// Iterators can be different lengths.

// Need to see if there is a match in the first place.
// In the constructor, we will find the first match, or no match at all (elements run out).
// Need a function to find a match.


public class SameIterator<E>  implements Iterator<E> {
   private Iterator<E> leftIter;
   private Iterator<E> rightIter;
   private E nextElement;

   public SameIterator(Iterator<E> left, Iterator<E> right) {
      leftIter = left;
      rightIter = right;
      nextElement = null;
      nextElement();
   }

   // function to find a match
   private void nextElement() {
      while(leftIter.hasNext() && rightIter.hasNext()) {
         E current_left = leftIter.next();
         E current_right = rightIter.next();
         if (current_left.equals(current_right)) {
            nextElement = current_left;
            return;
         }
      }
      nextElement = null;
   }

   @Override
   public E next() {
      if (!this.hasNext()) throw new NoSuchElementException();
      E temp = nextElement;
      nextElement();

      return temp;
   }

   @Override
   public boolean hasNext() { return nextElement != null; }

}

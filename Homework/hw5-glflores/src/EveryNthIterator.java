import java.util.Iterator;
import java.util.NoSuchElementException;

// Problem 1
// Constructor takes another iterator input and an integer n.
// EveryNthIterator returns every Nth element from the input, always
//                  starting with the first element.


// Reference: Lab#9 EvenIterator
// I can't construct an ArrayList because the input is not an array.

// Reference: Lab#9 EveryOther2
// Make a private instance variable for the iterator input.
// Constructor initializes iterator instance variable.
// Implement standard hasNext() method.
// Work on next() method.
// Include NoSuchElementException();
// Create temporary value. Value needs to be returned later.
// If there continues to be a next value, fromIter.next() needs to repeat
//      n-1 times. I guess this should be a for loop.
// I must make an integer instance variable and initialize it in the
//      constructor.
// Basically reuse code from next() in EveryOther2.
// The code passes all tests!!!

// Milestone#5 completed

// Questions
// How does it know when to stop?


public class EveryNthIterator<E> implements Iterator<E> {
    private Iterator<E> fromIter; // input
    private int number; // incrementing number
    private E nextElement;

    public EveryNthIterator(Iterator<E> iter, int n) {
        fromIter = iter;
        number = n;

        // always start with the first element
        nextElement = fromIter.next();
    }

    private void nextElement() {
        int loop = 0;
        while (fromIter.hasNext() && loop < number) {
            nextElement = fromIter.next();
            loop++;
        }
        if (loop != number) {
            nextElement = null;
        }
    }


    @Override
    public E next() {
        if (!this.hasNext()) throw new NoSuchElementException();
        E result = nextElement;
        nextElement();

        return result;
    }

    @Override
    public boolean hasNext() { return nextElement != null; }
}

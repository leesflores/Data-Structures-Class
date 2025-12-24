import java.util.Iterator;
import java.util.NoSuchElementException;

// Problem 2
// The constructor of Iterator EveryOther2 takes as input any
// iterator over elements of type E. The sequence it returns
// consists of every other element of iter, starting with 
// the first element of iter. See EveryOther2Test for examples.

public class EveryOther2<E> implements Iterator<E> {
        // you'll need to add instance variables
        private Iterator<E> fromIter;



        public EveryOther2(Iterator<E> iter){
                fromIter = iter;
        }

        @Override
        public boolean hasNext() { return fromIter.hasNext(); }

        @Override
        public E next() {
                if (!this.hasNext()) throw new NoSuchElementException();
                E temp = fromIter.next();

                if(fromIter.hasNext()) {
                        fromIter.next();
                }

                return temp;
        }
}


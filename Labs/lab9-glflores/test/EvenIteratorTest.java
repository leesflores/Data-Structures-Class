import org.junit.Test;

import java.util.NoSuchElementException;

public class EvenIteratorTest {

    @Test
    public void test1() {
        Integer[] input = {1,2,3,4,5,6};
        Integer[] expected = {2,4,6};
        TestUtilities.check(expected, new EvenIterator(input));
        // if you need to print the sequence, use this line instead, with true as a 3rd argument to check
        //TestUtilities.check(expected, new EvenIterator(input), true);
    }

    @Test
    public void test2() {
        Integer[] input = {5,7,9,11,13,15};
        Integer[] expected = {};
        TestUtilities.check(expected, new EvenIterator(input));
    }

    @Test
    public void test3() {
        Integer[] input = {5,7,9,2,13,15};
        Integer[] expected = {2};
        TestUtilities.check(expected, new EvenIterator(input));
    }

    @Test
    public void test4() {
        Integer[] input = {2,4,6,8,1,3,5};
        Integer[] expected = {2,4,6,8};
        TestUtilities.check(expected, new EvenIterator(input));
    }

    @Test
    public void test5() {
        Integer[] input = {99, 77, 55,22,44,66,88,1,3,5,7};
        Integer[] expected = {22,44,66,88};
        TestUtilities.check(expected, new EvenIterator(input));
    }

    @Test(expected = NoSuchElementException.class)
    public void test6() {
        // this test intentionally asks the EvenIterator for more
        // elements even after hasNext returns false
        Integer[] input = {99, 77, 55,22,44,66,88,1,3,5,7};
        Integer[] expected = {22,44,66,88};
        TestUtilities.checkBeyond(expected, new EvenIterator(input));
    }
}
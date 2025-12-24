import org.junit.Test;

import java.util.NoSuchElementException;

public class EveryOtherTest {
    @Test
    public void test1() {
        Integer[] input = {1,2,3,4,5,6};
        Integer[] expected = {1, 3, 5};
        TestUtilities.check(expected, new EveryOther(0,5, input));
        // if you need to print the sequence, use this line instead, with true as a 3rd argument to check
        //TestUtilities.check(expected, new EveryOther(0,5, input), true);
    }

    @Test
    public void test2() {
        Integer[] input = {5,7,9,11,13,15};
        Integer[] expected = {5,9};
        TestUtilities.check(expected, new EveryOther(0,2, input));
    }

    @Test
    public void test3() {
        Integer[] input = {5,7,9,11,13,15};
        Integer[] expected = {5};
        TestUtilities.check(expected, new EveryOther(0,1, input));
    }

    @Test
    public void test4() {
        Integer[] input = {1,2,3,4,5,6};
        Integer[] expected = {2, 4, 6};
        TestUtilities.check(expected, new EveryOther(1,5, input));
    }

    @Test
    public void test5() {
        String[] input = {"abc", "def", "ghi", "jkl", "mno", "pqr"};
        String[] expected = {"def", "jkl", "pqr"};
        TestUtilities.check(expected, new EveryOther(1,5, input));
    }

    @Test
    public void test6() {
        String[] input = {"a", "b", "c", "d", "e", "f"};
        String[] expected = {"a", "c"};
        TestUtilities.check(expected, new EveryOther(0,3, input));
    }

    @Test(expected = NoSuchElementException.class)
    public void test7() {
        // this test intentionally asks the EveryOther Iterator for more
        // elements even after hasNext returns false
        String[] input = {"a", "b", "c", "d", "e", "f"};
        String[] expected = {"a", "c"};
        TestUtilities.checkBeyond(expected, new EveryOther(0,3, input));
    }
}
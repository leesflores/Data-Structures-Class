import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

public class CountDuplicatedNumbersTest {

    @Test
    public void testTwo() {
        Integer[] input = {1, 3, 1, 4, 5 ,6, 3, 2};
        List<Integer> inputList = Arrays.asList(input);
        Assert.assertEquals(2, CountDuplicatedNumbers.countDuplicatedNumbers(inputList));
    }

    @Test
    public void testNone() {
        Integer[] input = {0, 1, 2, 3};
        List<Integer> inputList = Arrays.asList(input);
        Assert.assertEquals(0, CountDuplicatedNumbers.countDuplicatedNumbers(inputList));
    }

    @Test
    public void testManyOfOne() {
        Integer[] input = {0, 0, 0, 0, 7, 0};
        List<Integer> inputList = Arrays.asList(input);
        Assert.assertEquals(1, CountDuplicatedNumbers.countDuplicatedNumbers(inputList));
    }

    @Test
    public void testManyOfOne2() {
        Integer[] input = {0, 0, 0, 0, 7, 5, 0, 0, 0};
        List<Integer> inputList = Arrays.asList(input);
        Assert.assertEquals(1, CountDuplicatedNumbers.countDuplicatedNumbers(inputList));
    }

    @Test
    public void testVarious() {
        Integer[] input = {6, 8, 4, 5, 6, 4, 8, 6, 9, 8};
        List<Integer> inputList = Arrays.asList(input);
        Assert.assertEquals(3, CountDuplicatedNumbers.countDuplicatedNumbers(inputList));
    }

    @Test
    public void testVarious2() {
        Integer[] input = {110, 108, 106, 103, 102, 110, 109, 106, 104, 109, 108, 109};
        List<Integer> inputList = Arrays.asList(input);
        Assert.assertEquals(4, CountDuplicatedNumbers.countDuplicatedNumbers(inputList));
    }
}
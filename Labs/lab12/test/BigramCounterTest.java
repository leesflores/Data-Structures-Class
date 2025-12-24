import org.junit.Assert;
import org.junit.Test;

public class BigramCounterTest {
    @Test
    public void test1or0() {
        BigramCounter wc = new BigramCounter();
        wc.observePair("apple", "banana");
        Assert.assertEquals(0, wc.getCount("king", "queen"));
        Assert.assertEquals(0, wc.getCount("ice", "cream"));
        Assert.assertEquals(1, wc.getCount("apple", "banana"));
    }

    @Test
    public void test1or0More() {
        BigramCounter wc = new BigramCounter();
        wc.observePair("go", "green");
        wc.observePair("stop", "red");
        wc.observePair("choose", "yellow");
        Assert.assertEquals(1, wc.getCount("stop", "red"));
        Assert.assertEquals(0, wc.getCount("apple", "banana"));
        Assert.assertEquals(0, wc.getCount("choose", "green"));
        Assert.assertEquals(0, wc.getCount("go", "red"));
        Assert.assertEquals(1, wc.getCount("choose", "yellow"));
        Assert.assertEquals(1, wc.getCount("stop", "red"));
    }

    @Test
    public void testVariousAmounts() {
        BigramCounter wc = new BigramCounter();
        wc.observePair("stop", "red");
        wc.observePair("go", "green");
        wc.observePair("stop", "red");
        wc.observePair("choose", "yellow");
        wc.observePair("stop", "red");
        Assert.assertEquals(3, wc.getCount("stop", "red"));
        Assert.assertEquals(0, wc.getCount("apple", "banana"));
        Assert.assertEquals(0, wc.getCount("choose", "green"));
        Assert.assertEquals(0, wc.getCount("go", "red"));
        Assert.assertEquals(1, wc.getCount("choose", "yellow"));
        Assert.assertEquals(3, wc.getCount("stop", "red"));
    }

    @Test
    public void testOrders() {
        BigramCounter wc = new BigramCounter();
        wc.observePair("cat", "dog");
        wc.observePair("cat", "mouse");
        wc.observePair("cat", "dog");
        wc.observePair("mouse", "cat");
        Assert.assertEquals(2, wc.getCount("cat", "dog"));
        Assert.assertEquals(0, wc.getCount("dog", "cat"));
        Assert.assertEquals(1, wc.getCount("cat", "mouse"));
        Assert.assertEquals(1, wc.getCount("mouse", "cat"));
    }
}
import java.util.TreeMap;
import java.util.Map;

public class CollisionDetector {
    private final Map<Integer,Integer> hashcodeCounts = new TreeMap<>();
    private final int hashTableCapacity;

    public CollisionDetector(int simulatedCapacity) {
        hashTableCapacity = simulatedCapacity;
    }

    public void checkHashCode(int h) {
        int bucket = h % hashTableCapacity;
        Integer cnt = hashcodeCounts.get(bucket);
        if (cnt == null) {
            cnt = 0;
        }
        hashcodeCounts.put(bucket, cnt + 1);
    }

    public String getCollisionStats() {
        int longestChain = 0;
        int sumOfChains = 0;
        int numberOfBuckets = 0;
        for (Map.Entry<Integer,Integer> e : hashcodeCounts.entrySet()) {
            numberOfBuckets += 1;
            int numHere = e.getValue();
            longestChain = Math.max(longestChain, numHere);
            sumOfChains += numHere;
        }
        return "averageBucket=" + (float)sumOfChains/numberOfBuckets + " longestChain=" + longestChain;
    }
}

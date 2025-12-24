import net.datastructures.Map;
import net.datastructures.UnsortedTableMap;




public class BigramCounter {
    private final Map<Bigram, Integer> counts;

    public BigramCounter() {
       counts = new UnsortedTableMap<>();
    }

    public void observePair(String word1, String word2) {
        Bigram pair = new Bigram(word1, word2);
        Integer existingCount = counts.get(pair);
        Integer newCount;
        if (existingCount == null) {
            // we've never seen this pair of words
            newCount = 1;
        } else {
            // we have seen this pair, so increment the count
            newCount = existingCount + 1;
        }
        // update with the new count
        counts.put(pair, newCount);
    }

    public int getCount(String word1, String word2) {
        Bigram pair = new Bigram(word1, word2);
        Integer existingCount = counts.get(pair);
        if (existingCount == null) {
            // we've never seen this pair of words, so return 0
            return 0;
        } else {
            // we have seen this pair, here is its count
            return existingCount;
        }
    }

}

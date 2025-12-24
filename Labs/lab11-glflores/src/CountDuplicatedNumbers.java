import net.datastructures.Map;
import net.datastructures.UnsortedTableMap;

import java.util.List;

// Given a list of integers, count the number of duplicated integers.
// Map implementation:  keys to keep track of numbers
//                      value to keep track of how many times number has appeared

// Steps:
// Create a for loop to cycle through all the Integers in the List.
// I've created a map where the keys are the numbers and the values are
//      the occurrences of the numbers. How do I find out the number of
//      keys that have a value of 2 or greater?
// Use keySet() method.

public class CountDuplicatedNumbers {
    public static int countDuplicatedNumbers(List<Integer> numbers) {
        Map<Integer, Integer> m = new UnsortedTableMap<>();
        int duplicates = 0;

        for(Integer number : numbers) {
            if (m.get(number) == null) {
                m.put(number,1);
            } else {
                m.put(number,m.get(number)+1);
            }
        }

        for(Integer number : m.keySet()) {
            if(m.get(number) > 1) {
                duplicates++;
            }
        }


        return duplicates;
    }
}

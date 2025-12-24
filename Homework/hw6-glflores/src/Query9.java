import java.io.IOException;
import java.util.TreeMap;
import java.util.TreeSet;

public class Query9 {
    public static Iterable<String> Query9(Iterable<FlightRecord> input) {
        TreeMap<String, TreeMap<String, Integer>> states = new TreeMap<>();
        TreeSet<String> results = new TreeSet<>();

        // collecting data
        for (FlightRecord r : input) {

            // if state key doesn't exist
            if (!states.containsKey(r.DEST_STATE_ABR)) {
                states.put(r.DEST_STATE_ABR, new TreeMap<>());
            }

            TreeMap<String,Integer> tempMap = states.get(r.DEST_STATE_ABR);

            // if destination key doesn't exist
            if (!tempMap.containsKey(r.UNIQUE_CARRIER_NAME)) {
                tempMap.put(r.UNIQUE_CARRIER_NAME, 0);
            }

            // update destination value
            tempMap.replace(r.UNIQUE_CARRIER_NAME, tempMap.get(r.UNIQUE_CARRIER_NAME) + 1);
        }


        for (String r : states.keySet()) {
            TreeMap<String,Integer> tempMap = states.get(r);
            Integer maxVal = 0;
            String maxKey = null;

            for (String s : tempMap.keySet()) {
                if (tempMap.get(s) > maxVal) {
                    maxVal = tempMap.get(s);
                    maxKey = s;
                }
            }

            results.add(r+","+maxKey);
        }


        return results;
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights1990.csv");
        Iterable<String> rs = Query9(input);
        for (String r : rs) {
            System.out.println(r);
        }
    }
}

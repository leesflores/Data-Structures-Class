import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class Query6 {
    public static String Query6(Iterable<FlightRecord> input) {
        TreeMap<String,Integer> map = new TreeMap<>();
        Integer maxVal = 0;
        String maxKey = null;

        // collecting pairs of states and their flights
        for (FlightRecord r : input) {
            String tempKey;
            if (r.ORIGIN_STATE_ABR.compareTo(r.DEST_STATE_ABR) <= 0) {
                tempKey = "("+r.ORIGIN_STATE_ABR+","+r.DEST_STATE_ABR+")";
            } else {
                tempKey = "("+r.DEST_STATE_ABR+","+r.ORIGIN_STATE_ABR+")";
            }

            if (!map.containsKey(tempKey)) {
                map.put(tempKey, 0);
            }
            map.replace(tempKey, map.get(tempKey) + 1);
        }

        // finding maxKey
        for (String r : map.keySet()) {
            if (map.get(r) > maxVal) {
                maxVal = map.get(r);
                maxKey = r;
            }
        }

        return maxKey;
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights1990.csv");
        String r = Query6(input);
        System.out.println(r);
    }
}

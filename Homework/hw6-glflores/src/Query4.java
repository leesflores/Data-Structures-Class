import java.io.IOException;
import java.util.*;

public class Query4 {

    public static Iterable<String> Query4(Iterable<FlightRecord> input) {
        TreeMap<String,Integer> map = new TreeMap<>();
        TreeSet<String> results = new TreeSet<>();

        for (FlightRecord r : input) {
            if (r.ORIGIN.equals("CID")) {
                if (!map.containsKey(r.DEST)) {
                    map.put(r.DEST,0);
                }
                map.replace(r.DEST,map.get(r.DEST)+1);
            }
        }
        for (String r : map.keySet()) {
            results.add(r+"="+map.get(r));
        }

        return results;
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights2005.csv");
        Iterable<String> results = Query4(input);
        for (String s : results) {
            System.out.println(s);
        }
    }
}

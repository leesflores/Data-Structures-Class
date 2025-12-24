import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class Query5 {
    public static String Query5(Iterable<FlightRecord> input) {
        TreeMap<Integer,Integer> map = new TreeMap<>();
        Integer maxMonth = null;
        Integer maxNum = 0;

        // collecting month keys and values
        for (FlightRecord r : input) {
            if (!map.containsKey(r.MONTH)) {
                map.put(r.MONTH,0);
            }
            map.replace(r.MONTH,map.get(r.MONTH)+1);
        }

        for (Integer r : map.keySet()) {
            if (map.get(r) > maxNum) {
                maxNum = map.get(r);
                maxMonth = r;
            }
        }

        return maxMonth+" had "+maxNum+" flights";
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights1990.csv");
        String r = Query5(input);
        System.out.println(r);
    }
}

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.*;

public class Query8 {
    public static Iterable<String> Query8(Iterable<FlightRecord> input) {
        TreeMap<String, Float> totalFlights = new TreeMap<>();
        TreeMap<String,Float> intraFlights = new TreeMap<>();
        TreeSet<String> results = new TreeSet<>();

        // collecting data for totalFlights and intraFlights
        for (FlightRecord r : input) {
            if (Objects.equals(r.ORIGIN_STATE_ABR, r.DEST_STATE_ABR)) {

                // intrastate flights for intraFlights
                if (!intraFlights.containsKey(r.ORIGIN_STATE_ABR)) {
                    intraFlights.put(r.ORIGIN_STATE_ABR, (float) 0);
                }
                intraFlights.replace(r.ORIGIN_STATE_ABR, intraFlights.get(r.ORIGIN_STATE_ABR) + 1);
            }

            // remaining flights for totalFlights
            if (!totalFlights.containsKey(r.ORIGIN_STATE_ABR)) {
                totalFlights.put(r.ORIGIN_STATE_ABR, (float) 0);
            }
            totalFlights.replace(r.ORIGIN_STATE_ABR,totalFlights.get(r.ORIGIN_STATE_ABR)+1);
        }

        // calculating percentages and putting all info in set
        for (String r : intraFlights.keySet()) {

            Float temp = intraFlights.get(r) / totalFlights.get(r);
            DecimalFormat df = new DecimalFormat("#.000");
            String withThreeDigits = df.format(temp);

            results.add(r+"="+withThreeDigits);
        }

        return results;
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights2020.csv");
        Iterable<String> rs = Query8(input);
        for (String r : rs) {
            System.out.println(r);
        }
    }
}

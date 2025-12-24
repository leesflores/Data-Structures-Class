import java.io.IOException;
import java.util.*;

public class Query7 {
    public static Iterable<String> Query7(Iterable<FlightRecord> input) {
        TreeSet<String> results = new TreeSet<>();

        // collecting all states in the dataset
        for (FlightRecord r : input) {
            results.add(r.ORIGIN_STATE_ABR);
            results.add(r.DEST_STATE_ABR);
        }

        for (FlightRecord r : input) {
            if (r.ORIGIN_STATE_ABR.equals("IA")) {
                results.remove(r.DEST_STATE_ABR);
            }
        }

        return results;
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights1990.csv");
        Iterable<String> rs = Query7(input);
        for (String r : rs) {
            System.out.println(r);
        }
    }
}

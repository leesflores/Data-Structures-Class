import java.io.IOException;
import java.util.*;

public class Query10 {

    public static Iterable<String> Query10(Iterable<FlightRecord> input) {
        TreeSet<String> layovers = new TreeSet<>();
        TreeSet<String> results = new TreeSet<>();

        for (FlightRecord r : input) {
            if (Objects.equals(r.ORIGIN, "CID")) {
                layovers.add(r.DEST);
            }
        }

        for (FlightRecord r: input) {
            if (Objects.equals(r.DEST, "LAX")) {
                if (layovers.contains(r.ORIGIN)) {
                    results.add("CID->"+r.ORIGIN+"->LAX");
                }
            }
        }

        return results;
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights2020.csv");
        Timer t = new Timer();
        t.start();
        Iterable<String> results = Query10(input);
        t.end();
        for (String s : results) {
            System.out.println(s);
        }
        System.out.println(t.elapsedSeconds());
    }
}

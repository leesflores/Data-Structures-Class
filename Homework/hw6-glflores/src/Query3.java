import java.io.IOException;
import java.util.*;

public class Query3 {

    public static int Query3(Iterable<FlightRecord> input) {
        TreeSet<String> results = new TreeSet<>();

        for (FlightRecord r : input) {
            if (r.ORIGIN.equals("CID")) {
                results.add(r.DEST + ", " + r.DEST_STATE_ABR);
            }
        }
        return results.size();
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights2020.csv");
        int results = Query3(input);
        System.out.println(results);
    }
}

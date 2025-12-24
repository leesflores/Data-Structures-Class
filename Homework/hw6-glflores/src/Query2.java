import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.util.*;

// Notes
// Set is an Iterable. It extends Iterable.


public class Query2 {

    public static Iterable<String> Query2(Iterable<FlightRecord> input) {
        TreeSet<String> results = new TreeSet<>();

        for (FlightRecord r : input) {
            if (r.ORIGIN.equals("CID")) {
                results.add(r.DEST + ", " + r.DEST_STATE_ABR);
            }
        }
        return results;
    }

    public static void main(String[] args) throws IOException {
        Iterable<FlightRecord> input = DataImporter.getData("flights/flights2005.csv");
        Iterable<String> results = Query2(input);
        for (String s : results) {
            System.out.println(s);
        }
    }
}

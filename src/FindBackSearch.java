
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FindBackSearch {

    // Read records from a text file
    public static List<String> loadRecords(String fileName)
            throws IOException {

        List<String> records = new ArrayList<>();

        Path path = Path.of(fileName);

        if (!Files.exists(path)) {
            return records;
        }

        List<String> lines = Files.readAllLines(path);

        StringBuilder record = new StringBuilder();

        for (String line : lines) {

            if (line.startsWith("----------------")) {

                if (record.length() > 0) {
                    records.add(record.toString());
                    record.setLength(0);
                }

            } else {
                record.append(line).append("\n");
            }
        }

        // Add the last record if the file doesn't end with a separator
        if (record.length() > 0) {
            records.add(record.toString());
        }

        return records;
    }

    // Display all records from a selected file
    public static void viewItems(String fileName, String heading)
            throws IOException {

        System.out.println("\n===== " + heading + " =====");

        List<String> records = loadRecords(fileName);

        if (records.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        for (String record : records) {
            System.out.println(record);
            System.out.println("-----------------------------");
        }
    }

    // Search lost and found records using item name
    public static void searchByItemName(String keyword)
            throws IOException {

        System.out.println("\n===== SEARCH RESULTS =====");

        String[] files = {"lost_items.txt", "found_items.txt"};

        boolean found = false;

        for (String fileName : files) {

            List<String> records = loadRecords(fileName);

            for (String record : records) {

                String[] lines = record.split("\n");

                for (String line : lines) {

                    if (line.toLowerCase().startsWith("item name:")) {

                        if (line.toLowerCase().contains(
                                keyword.toLowerCase())) {

                            System.out.println(record);
                            System.out.println(
                                    "-----------------------------"
                            );

                            found = true;
                        }

                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No matching items found.");
        }
    }
}


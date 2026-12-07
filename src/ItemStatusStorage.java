
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ItemStatusStorage {

    private static final String STATUS_FILE = "item_status.txt";

    // Find the item type using its unique ID
    private static String findItemType(String itemId)
            throws IOException {

        String[] files = {
                "lost_items.txt",
                "found_items.txt"
        };

        for (String fileName : files) {

            List<String> records =
                    FindBackSearch.loadRecords(fileName);

            for (String record : records) {

                String[] lines = record.split("\n");

                for (String line : lines) {

                    if (line.trim().equalsIgnoreCase(
                            "Item ID: " + itemId)) {

                        if (fileName.equals("lost_items.txt")) {
                            return "LOST";
                        } else {
                            return "FOUND";
                        }
                    }
                }
            }
        }

        return null;
    }

    // Update recovery status using Item ID
    public static boolean updateStatus(
            String itemId, String status) throws IOException {

        String itemType = findItemType(itemId);

        if (itemType == null) {
            return false;
        }

        Path path = Path.of(STATUS_FILE);

        List<String> lines = new ArrayList<>();

        if (Files.exists(path)) {
            lines.addAll(Files.readAllLines(path));
        }

        String newRecord =
                itemId + "|" + itemType + "|" +
                        status.toUpperCase();

        boolean updated = false;

        for (int i = 0; i < lines.size(); i++) {

            String[] parts = lines.get(i).split("\\|", 3);

            if (parts.length == 3 &&
                    parts[0].equalsIgnoreCase(itemId)) {

                lines.set(i, newRecord);
                updated = true;
                break;
            }
        }

        if (!updated) {
            lines.add(newRecord);
        }

        Files.write(path, lines);

        return true;
    }

    // View recovery status using Item ID
    public static String viewStatus(String itemId)
            throws IOException {

        String itemType = findItemType(itemId);

        if (itemType == null) {
            return "Item not found! Please check the Item ID.";
        }

        Path path = Path.of(STATUS_FILE);

        if (Files.exists(path)) {

            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {

                String[] parts = line.split("\\|", 3);

                if (parts.length == 3 &&
                        parts[0].equalsIgnoreCase(itemId)) {

                    return "Item ID: " + parts[0] +
                            "\nItem Type: " + parts[1] +
                            "\nRecovery Status: " + parts[2];
                }
            }
        }

        return "Item ID: " + itemId +
                "\nItem Type: " + itemType +
                "\nRecovery Status: PENDING";
    }
}

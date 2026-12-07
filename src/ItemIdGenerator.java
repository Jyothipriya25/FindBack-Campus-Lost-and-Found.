
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ItemIdGenerator {

    public static String generateId() throws IOException {

        int maxId = 0;

        String[] files = {
                "lost_items.txt",
                "found_items.txt"
        };

        for (String fileName : files) {

            Path path = Path.of(fileName);

            if (!Files.exists(path)) {
                continue;
            }

            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {

                if (line.startsWith("Item ID: FB")) {

                    String number = line.substring(11);

                    try {
                        int id = Integer.parseInt(number);

                        if (id > maxId) {
                            maxId = id;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid item ID found: " + line);
                    }
                }
            }
        }

        return "FB" + String.format("%03d", maxId + 1);
    }
}


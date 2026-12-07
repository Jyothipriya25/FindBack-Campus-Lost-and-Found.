import java.io.FileWriter;
import java.io.IOException;

public class FoundItemStorage {

    public static void saveFoundItem(FoundItem item)
            throws IOException {

        try (FileWriter writer =
                     new FileWriter("found_items.txt", true)) {

            writer.write(
                    "Item Name: " + item.getItemName() + "\n" +
                            "Item ID: " + item.getItemId() + "\n" +
                            "Category: " + item.getCategory() + "\n" +
                            "Colour: " + item.getColor() + "\n" +
                            "Location Found: " + item.getLocation() + "\n" +
                            "Date Found: " + item.getDate() + "\n" +
                            "Contact: " + item.getContact() + "\n" +
                            "-----------------------------\n"
            );
        }

        System.out.println(
                "Found item saved successfully! ID: " +
                        item.getItemId()
        );
    }
}
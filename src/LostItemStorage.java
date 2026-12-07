
import java.io.FileWriter;
import java.io.IOException;

public class LostItemStorage {

    public static void saveLostItem(LostItem item)
            throws IOException {

        try (FileWriter writer =
                     new FileWriter("lost_items.txt", true)) {

            writer.write(
                    "Item Name: " + item.getItemName() + "\n" +
                            "Item ID: " + item.getItemId() + "\n" +
                            "Category: " + item.getCategory() + "\n" +
                            "Colour: " + item.getColor() + "\n" +
                            "Location: " + item.getLocation() + "\n" +
                            "Date: " + item.getDate() + "\n" +
                            "Contact: " + item.getContact() + "\n" +
                            "-----------------------------\n"
            );
        }

        System.out.println(
                "Lost item saved successfully! ID: " +
                        item.getItemId()
        );
    }
}


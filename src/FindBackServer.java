
import java.net.ServerSocket;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

public class FindBackServer {

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(5000);

        System.out.println("FindBack Server Started!");
        System.out.println("Waiting for clients...");

        while (true) {

            Socket clientSocket = server.accept();

            System.out.println("New client connected!");

            Thread clientThread = new Thread(
                    () -> handleClient(clientSocket)
            );

            clientThread.start();
        }
    }

    public static void handleClient(Socket socket) {

        try (
                Socket client = socket;
                DataInputStream input =
                        new DataInputStream(client.getInputStream());
                DataOutputStream output =
                        new DataOutputStream(client.getOutputStream())
        ) {

            String command = input.readUTF();

            // 1. Register Lost Item
            if (command.equals("REGISTER_LOST")) {

                String itemName = input.readUTF();
                String category = input.readUTF();
                String color = input.readUTF();
                String location = input.readUTF();
                String date = input.readUTF();
                String contact = input.readUTF();

                synchronized (ItemIdGenerator.class) {

                    String itemId = ItemIdGenerator.generateId();

                    LostItem item = new LostItem(
                            itemId, itemName, category, color,
                            location, date, contact
                    );

                    LostItemStorage.saveLostItem(item);

                    output.writeUTF(
                            "Lost item registered successfully! Item ID: "
                                    + itemId
                    );
                }

            }

            // 2. Register Found Item
            else if (command.equals("REGISTER_FOUND")) {

                String itemName = input.readUTF();
                String category = input.readUTF();
                String color = input.readUTF();
                String location = input.readUTF();
                String date = input.readUTF();
                String contact = input.readUTF();

                synchronized (ItemIdGenerator.class) {

                    String itemId = ItemIdGenerator.generateId();

                    FoundItem item = new FoundItem(
                            itemId, itemName, category, color,
                            location, date, contact
                    );

                    FoundItemStorage.saveFoundItem(item);

                    output.writeUTF(
                            "Found item registered successfully! Item ID: "
                                    + itemId
                    );
                }

            }

            // 3. View Lost Items
            else if (command.equals("VIEW_LOST")) {

                List<String> records =
                        FindBackSearch.loadRecords("lost_items.txt");

                output.writeUTF(String.join(
                        "\n-----------------------------\n",
                        records
                ));

            }

            // 4. View Found Items
            else if (command.equals("VIEW_FOUND")) {

                List<String> records =
                        FindBackSearch.loadRecords("found_items.txt");

                output.writeUTF(String.join(
                        "\n-----------------------------\n",
                        records
                ));

            }


            // 5. Search Item by Name or Item ID
            else if (command.equals("SEARCH_ITEM")) {

                String keyword = input.readUTF();

                StringBuilder result = new StringBuilder();

                String[] files = {
                        "lost_items.txt",
                        "found_items.txt"
                };

                for (String fileName : files) {

                    List<String> records =
                            FindBackSearch.loadRecords(fileName);

                    for (String record : records) {

                        if (record.toLowerCase().contains(
                                keyword.toLowerCase())) {

                            result.append(record)
                                    .append("\n-----------------------------\n");
                        }
                    }
                }

                if (result.length() == 0) {
                    result.append("No matching items found.");
                }

                output.writeUTF(result.toString());

            }



            // 6. Update Recovery Status using Item ID
            else if (command.equals("UPDATE_STATUS")) {

                String itemId = input.readUTF();
                String status = input.readUTF();

                if (!status.equalsIgnoreCase("PENDING") &&
                        !status.equalsIgnoreCase("RECOVERED")) {

                    output.writeUTF("Invalid status!");

                } else {

                    boolean updated =
                            ItemStatusStorage.updateStatus(
                                    itemId, status
                            );

                    if (updated) {
                        output.writeUTF(
                                "Recovery status updated successfully!"
                        );
                    } else {
                        output.writeUTF(
                                "Item not found! Please check the Item ID."
                        );
                    }
                }
            }



            // 7. View Recovery Status using Item ID
            else if (command.equals("VIEW_STATUS")) {

                String itemId = input.readUTF();

                String status =
                        ItemStatusStorage.viewStatus(itemId);

                output.writeUTF(status);
            }


            // Invalid Command
            else {

                output.writeUTF("Invalid request!");
            }

            output.flush();

        } catch (IOException e) {

            System.out.println(
                    "Client communication error: " + e.getMessage()
            );
        }
    }
}

import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Scanner;

public class FindBackClient {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        try (
                Socket socket = new Socket("127.0.0.1", 5000);
                DataOutputStream output =
                        new DataOutputStream(socket.getOutputStream());
                DataInputStream input =
                        new DataInputStream(socket.getInputStream())
        ) {

            System.out.println("\n===== FINDBACK SYSTEM =====");
            System.out.println("1. Register Lost Item");
            System.out.println("2. Register Found Item");
            System.out.println("3. View Lost Items");
            System.out.println("4. View Found Items");
            System.out.println("5. Search Item");
            System.out.println("6. Update Recovery Status");
            System.out.println("7. View Recovery Status");

            System.out.print("\nEnter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            String command;

            if (choice == 1) {
                command = "REGISTER_LOST";
            } else if (choice == 2) {
                command = "REGISTER_FOUND";
            } else if (choice == 3) {
                command = "VIEW_LOST";
            } else if (choice == 4) {
                command = "VIEW_FOUND";
            } else if (choice == 5) {
                command = "SEARCH_ITEM";
            } else if (choice == 6) {
                command = "UPDATE_STATUS";
            } else if (choice == 7) {
                command = "VIEW_STATUS";
            } else {
                System.out.println("Invalid choice!");
                return;
            }

            output.writeUTF(command);

            // Register Lost or Found Item
            if (choice == 1 || choice == 2) {

                System.out.print("Enter item name: ");
                String itemName = scanner.nextLine();

                System.out.print("Enter category: ");
                String category = scanner.nextLine();

                System.out.print("Enter colour: ");
                String color = scanner.nextLine();

                System.out.print("Enter location: ");
                String location = scanner.nextLine();

                System.out.print("Enter date (DD-MM-YYYY): ");
                String date = scanner.nextLine();

                System.out.print("Enter contact details: ");
                String contact = scanner.nextLine();

                output.writeUTF(itemName);
                output.writeUTF(category);
                output.writeUTF(color);
                output.writeUTF(location);
                output.writeUTF(date);
                output.writeUTF(contact);
            }

            // Search Item
            else if (choice == 5) {

                System.out.print("Enter item name or ID to search: ");
                String keyword = scanner.nextLine();

                output.writeUTF(keyword);
            }

            // Update or View Recovery Status
            else if (choice == 6 || choice == 7) {

                System.out.print("Enter Item ID: ");
                String itemId = scanner.nextLine();

                output.writeUTF(itemId);

                if (choice == 6) {

                    System.out.println("1. Pending");
                    System.out.println("2. Recovered");

                    System.out.print("Select new status: ");

                    int statusChoice =
                            Integer.parseInt(scanner.nextLine());

                    String status;

                    if (statusChoice == 1) {
                        status = "PENDING";
                    } else if (statusChoice == 2) {
                        status = "RECOVERED";
                    } else {
                        System.out.println("Invalid status!");
                        return;
                    }

                    output.writeUTF(status);
                }
            }

            output.flush();

            String response = input.readUTF();

            System.out.println("\n===== SERVER RESPONSE =====");
            System.out.println(response);
        }
    }
}

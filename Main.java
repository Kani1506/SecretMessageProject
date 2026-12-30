
import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        SecretMessageManager manager = new SecretMessageManager();
        MessageStorage storage = new MessageStorage();

        while (true) {

            try {
                System.out.println("\n===== SECRET MESSAGE SYSTEM =====");
                System.out.println("1. Lock Message");
                System.out.println("2. Unlock Message");
                System.out.println("3. View History");
                System.out.println("4. Search Message");
                System.out.println("5. Delete History");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(input.nextLine());

                if (choice == 6) {
                    System.out.println("Thank you!");
                    break;
                }

                if (choice == 3) {
                    storage.viewMessages();
                    continue;
                }

                if (choice == 4) {
                    System.out.print("Enter Message ID: ");
                    int id = Integer.parseInt(input.nextLine());
                    storage.searchMessage(id);
                    continue;
                }

                if (choice == 5) {
                    storage.deleteMessages();
                    continue;
                }

                if (choice != 1 && choice != 2) {
                    System.out.println("Invalid choice!");
                    continue;
                }

                System.out.print("Enter your message: ");
                String message = input.nextLine();

                if (message.trim().isEmpty()) {
                    System.out.println("Message cannot be empty!");
                    continue;
                }

                System.out.println("1. Letter Shift");
                System.out.println("2. Reverse");
                System.out.println("3. Swap Characters");

                System.out.print("Select method: ");
                int method = Integer.parseInt(input.nextLine());

                String result = manager.processMessage(
                        message, method, choice == 1
                );

                System.out.println("Result: " + result);

                if (choice == 1) {

                    String methodName = "";

                    if (method == 1) methodName = "Letter Shift";
                    else if (method == 2) methodName = "Reverse";
                    else if (method == 3) methodName = "Swap";

                    int id = storage.addMessage(
                            message, result, methodName
                    );

                    System.out.println("Message ID: " + id);
                    System.out.println("Message saved successfully!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter numbers only!");

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        input.close();
    }
}

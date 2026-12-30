
import java.util.ArrayList;
import java.io.*;

class MessageStorage {

    private ArrayList<MessageRecord> history = new ArrayList<>();
    private int nextId = 1;

    private final String FILE_NAME = "message_history.txt";

    MessageStorage() {
        loadMessages();
    }

    public int addMessage(String original, String locked, String method) {

        MessageRecord record = new MessageRecord(
                nextId, original, locked, method
        );

        history.add(record);

        saveMessage(record);

        return nextId++;
    }

    public void saveMessage(MessageRecord record) {

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {

            writer.write(record.getMessageId() + "|" +
                    record.getMethod() + "|" +
                    record.getOriginalMessage() + "|" +
                    record.getLockedMessage() + "\n");

        } catch (IOException e) {
            System.out.println("File saving error!");
        }
    }

    public void loadMessages() {

        try (BufferedReader reader =
                new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", 4);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);

                    MessageRecord record = new MessageRecord(
                            id, data[2], data[3], data[1]
                    );

                    history.add(record);
                    nextId = Math.max(nextId, id + 1);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("New history file will be created.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("File reading error!");
        }
    }

    public void viewMessages() {

        if (history.isEmpty()) {
            System.out.println("No messages found.");
            return;
        }

        for (MessageRecord record : history) {
            System.out.println("ID: " + record.getMessageId());
            System.out.println("Original: " + record.getOriginalMessage());
            System.out.println("Locked: " + record.getLockedMessage());
            System.out.println("Method: " + record.getMethod());
            System.out.println("-------------------");
        }
    }

    public void searchMessage(int id) {

        for (MessageRecord record : history) {

            if (record.getMessageId() == id) {
                System.out.println("Message Found!");
                System.out.println("Original: " + record.getOriginalMessage());
                System.out.println("Locked: " + record.getLockedMessage());
                System.out.println("Method: " + record.getMethod());
                return;
            }
        }

        System.out.println("Message ID not found!");
    }

    public void deleteMessages() {

        history.clear();
        nextId = 1;

        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            writer.write("");
            System.out.println("All messages deleted!");

        } catch (IOException e) {
            System.out.println("File deletion error!");
        }
    }
}

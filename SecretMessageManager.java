
class SecretMessageManager {

    public String processMessage(String message, int choice, boolean lock) {

        Message messageObject;

        switch (choice) {

            case 1:
                messageObject = new ShiftMessage(message);
                break;

            case 2:
                messageObject = new ReverseMessage(message);
                break;

            case 3:
                messageObject = new SwapMessage(message);
                break;

            default:
                throw new IllegalArgumentException("Invalid choice!");
        }

        if (lock) {
            return messageObject.lock();
        } else {
            return messageObject.unlock();
        }
    }
}

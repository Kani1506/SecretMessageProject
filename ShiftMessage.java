
class ShiftMessage extends Message {

    private int key = 3;

    ShiftMessage(String message) {
        super(message);
    }

    @Override
    public String lock() {
        StringBuilder result = new StringBuilder();

        for (char ch : getMessage().toCharArray()) {

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' + key) % 26);
            }
            else if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' + key) % 26);
            }

            result.append(ch);
        }

        return result.toString();
    }

    @Override
    public String unlock() {
        StringBuilder result = new StringBuilder();

        for (char ch : getMessage().toCharArray()) {

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' - key + 26) % 26);
            }
            else if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' - key + 26) % 26);
            }

            result.append(ch);
        }

        return result.toString();
    }
}


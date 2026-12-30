
class SwapMessage extends Message {

    SwapMessage(String message) {
        super(message);
    }

    @Override
    public String lock() {
        char[] letters = getMessage().toCharArray();

        for (int i = 0; i < letters.length - 1; i += 2) {
            char temp = letters[i];
            letters[i] = letters[i + 1];
            letters[i + 1] = temp;
        }

        return new String(letters);
    }

    @Override
    public String unlock() {
        return lock();
    }
}

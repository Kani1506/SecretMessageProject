
class ReverseMessage extends Message {

    ReverseMessage(String message) {
        super(message);
    }

    @Override
    public String lock() {
        return new StringBuilder(getMessage())
                .reverse()
                .toString();
    }

    @Override
    public String unlock() {
        return new StringBuilder(getMessage())
                .reverse()
                .toString();
    }
}

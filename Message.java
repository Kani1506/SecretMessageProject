
abstract class Message {

    private String message;

    Message(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public abstract String lock();

    public abstract String unlock();
}

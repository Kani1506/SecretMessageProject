
class MessageRecord {

    private int messageId;
    private String originalMessage;
    private String lockedMessage;
    private String method;

    MessageRecord(int messageId, String originalMessage,
                  String lockedMessage, String method) {

        this.messageId = messageId;
        this.originalMessage = originalMessage;
        this.lockedMessage = lockedMessage;
        this.method = method;
    }

    public int getMessageId() {
        return messageId;
    }

    public String getOriginalMessage() {
        return originalMessage;
    }

    public String getLockedMessage() {
        return lockedMessage;
    }

    public String getMethod() {
        return method;
    }
}


public class Letter extends Document {
    private String recipientName;
    private String greeting;

    public Letter(String title, String author, String content, String recipientName, String greeting) {
        super(title, author, content);
        this.recipientName = recipientName;
        this.greeting = greeting;
    }

    @Override
    public String getType() { return "Letter"; }

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }

    public String getGreeting() { return greeting; }
    public void setGreeting(String greeting) { this.greeting = greeting; }

    @Override
    public String toString() {
        return super.toString() + " (To: " + recipientName + ", Greeting: " + greeting + ")";
    }
}

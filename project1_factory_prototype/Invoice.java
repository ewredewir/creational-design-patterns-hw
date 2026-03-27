public class Invoice extends Document {
    private double amount;
    private String recipient;

    public Invoice(String title, String author, String content, double amount, String recipient) {
        super(title, author, content);
        this.amount = amount;
        this.recipient = recipient;
    }

    @Override
    public String getType() { return "Invoice"; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }

    @Override
    public String toString() {
        return super.toString() + " (Amount: $" + amount + ", To: " + recipient + ")";
    }
}

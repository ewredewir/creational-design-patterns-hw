/**
 * FACTORY PATTERN: Creates Document objects based on a type string.
 * The client doesn't need to know the concrete class being instantiated.
 */
public class DocumentFactory {

    public static Document createDocument(String type, String title, String author) {
        switch (type.toLowerCase()) {
            case "report":
                return new Report(title, author, "[Report content]", "General");
            case "invoice":
                return new Invoice(title, author, "[Invoice content]", 0.0, "N/A");
            case "letter":
                return new Letter(title, author, "[Letter content]", "N/A", "Dear Sir/Madam");
            default:
                throw new IllegalArgumentException("Unknown document type: " + type);
        }
    }
}

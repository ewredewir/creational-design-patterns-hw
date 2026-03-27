import java.util.ArrayList;
import java.util.List;

/**
 * Manages the collection of documents: adding, listing, finding, and printing.
 * (Extracted from the original large DocumentManagerBefore class.)
 */
public class DocumentStore {

    private List<Document> documents = new ArrayList<>();

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public List<Document> getAllDocuments() {
        return documents;
    }

    public Document findByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }

    public void listDocuments() {
        System.out.println("=== All Documents in Store ===");
        for (int i = 0; i < documents.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + documents.get(i));
        }
    }

    public void printDocument(String title) {
        Document doc = findByTitle(title);
        if (doc != null) {
            System.out.println("--- Printing: " + doc.getTitle() + " ---");
            System.out.println("  Type       : " + doc.getType());
            System.out.println("  Author     : " + doc.getAuthor());
            System.out.println("  Content    : " + doc.getContent());
            System.out.println("  Created at : " + doc.getCreationDate());
            System.out.println("-------------------------------");
        } else {
            System.out.println("Document not found: " + title);
        }
    }
}

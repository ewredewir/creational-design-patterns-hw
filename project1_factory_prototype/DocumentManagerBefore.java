import java.util.*;

/**
 * BEFORE REFACTORING — Large class with 6+ methods handling everything:
 * document creation, cloning (prototype), storage, listing, printing, editing.
 * This class will be decomposed into: DocumentFactory, DocumentPrototypeRegistry, DocumentStore.
 */
class DocumentManagerBefore {

    private List<Map<String, String>> documents = new ArrayList<>();
    private Map<String, Map<String, String>> templates = new HashMap<>();

    // Method 1: Create a document by type (Factory responsibility)
    public Map<String, String> createDocument(String type, String title, String author) {
        Map<String, String> doc = new HashMap<>();
        doc.put("title", title);
        doc.put("author", author);
        doc.put("creationDate", new Date().toString());

        switch (type.toLowerCase()) {
            case "report":
                doc.put("type", "Report");
                doc.put("reportCategory", "General");
                doc.put("content", "[Report content placeholder]");
                break;
            case "invoice":
                doc.put("type", "Invoice");
                doc.put("amount", "0.0");
                doc.put("recipient", "N/A");
                doc.put("content", "[Invoice content placeholder]");
                break;
            case "letter":
                doc.put("type", "Letter");
                doc.put("recipientName", "N/A");
                doc.put("greeting", "Dear Sir/Madam");
                doc.put("content", "[Letter content placeholder]");
                break;
            default:
                System.out.println("Unknown document type: " + type);
                return null;
        }
        documents.add(doc);
        return doc;
    }

    // Method 2: Register a template (Prototype responsibility)
    public void registerTemplate(String name, Map<String, String> doc) {
        templates.put(name, new HashMap<>(doc));
    }

    // Method 3: Clone a template (Prototype responsibility)
    public Map<String, String> cloneTemplate(String name) {
        Map<String, String> template = templates.get(name);
        if (template != null) {
            Map<String, String> clone = new HashMap<>(template);
            clone.put("creationDate", new Date().toString());
            documents.add(clone);
            return clone;
        }
        System.out.println("Template not found: " + name);
        return null;
    }

    // Method 4: List all documents (Store responsibility)
    public void listDocuments() {
        System.out.println("=== All Documents ===");
        for (int i = 0; i < documents.size(); i++) {
            Map<String, String> doc = documents.get(i);
            System.out.println((i + 1) + ". [" + doc.get("type") + "] " + doc.get("title") + " by " + doc.get("author"));
        }
    }

    // Method 5: Find a document by title (Store responsibility)
    public Map<String, String> findByTitle(String title) {
        for (Map<String, String> doc : documents) {
            if (doc.get("title").equals(title)) {
                return doc;
            }
        }
        return null;
    }

    // Method 6: Print a document (Store responsibility)
    public void printDocument(String title) {
        Map<String, String> doc = findByTitle(title);
        if (doc != null) {
            System.out.println("--- Printing Document ---");
            for (Map.Entry<String, String> entry : doc.entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }
            System.out.println("-------------------------");
        } else {
            System.out.println("Document not found: " + title);
        }
    }

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println(" BEFORE Refactoring: Single Large DocumentManager");
        System.out.println("====================================================");

        DocumentManagerBefore mgr = new DocumentManagerBefore();

        // Factory-like creation
        Map<String, String> report = mgr.createDocument("report", "Q1 Sales Report", "Alice");
        mgr.createDocument("invoice", "Invoice #101", "Bob");

        // Prototype-like cloning
        mgr.registerTemplate("quarterly-report", report);
        Map<String, String> cloned = mgr.cloneTemplate("quarterly-report");
        if (cloned != null) {
            cloned.put("title", "Q2 Sales Report");
        }

        // Store-like operations
        mgr.listDocuments();
        mgr.printDocument("Q1 Sales Report");

        System.out.println("\nThis class handles Factory, Prototype, and Store responsibilities.");
        System.out.println("It should be refactored into separate classes.\n");
    }
}

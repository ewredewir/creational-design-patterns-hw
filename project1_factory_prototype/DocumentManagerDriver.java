/**
 * DRIVER: Demonstrates Factory Pattern, Prototype Pattern, and the
 * large-class refactoring (DocumentManagerBefore -> DocumentFactory +
 * DocumentPrototypeRegistry + DocumentStore).
 */
public class DocumentManagerDriver {

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println(" AFTER Refactoring: Factory + Prototype + Store (3 classes)");
        System.out.println("============================================================\n");

        // --- FACTORY PATTERN DEMO ---
        System.out.println(">>> FACTORY PATTERN: Creating documents by type <<<");
        Document report = DocumentFactory.createDocument("report", "Q1 Sales Report", "Alice");
        Document invoice = DocumentFactory.createDocument("invoice", "Invoice #101", "Bob");
        Document letter = DocumentFactory.createDocument("letter", "Welcome Letter", "Carol");

        System.out.println("Created: " + report);
        System.out.println("Created: " + invoice);
        System.out.println("Created: " + letter);

        // Customize the created documents
        ((Report) report).setReportCategory("Finance");
        ((Invoice) invoice).setAmount(2500.00);
        ((Invoice) invoice).setRecipient("Acme Corp");
        ((Letter) letter).setRecipientName("David");
        ((Letter) letter).setGreeting("Dear David");
        letter.setContent("Welcome to our company! We are glad to have you.");

        System.out.println("\nAfter customization:");
        System.out.println("  " + report);
        System.out.println("  " + invoice);
        System.out.println("  " + letter);

        // --- PROTOTYPE PATTERN DEMO ---
        System.out.println("\n>>> PROTOTYPE PATTERN: Registering and cloning templates <<<");
        DocumentPrototypeRegistry registry = new DocumentPrototypeRegistry();
        registry.registerPrototype("quarterly-report", report);
        registry.registerPrototype("standard-invoice", invoice);
        registry.registerPrototype("welcome-letter", letter);

        registry.listPrototypes();

        // Clone templates
        Document q2Report = registry.getClone("quarterly-report");
        q2Report.setTitle("Q2 Sales Report");

        Document invoice2 = registry.getClone("standard-invoice");
        invoice2.setTitle("Invoice #102");
        ((Invoice) invoice2).setAmount(3200.00);
        ((Invoice) invoice2).setRecipient("Beta Inc");

        Document letter2 = registry.getClone("welcome-letter");
        letter2.setTitle("Welcome Letter - Eve");
        ((Letter) letter2).setRecipientName("Eve");
        ((Letter) letter2).setGreeting("Dear Eve");

        System.out.println("\nCloned and customized:");
        System.out.println("  " + q2Report);
        System.out.println("  " + invoice2);
        System.out.println("  " + letter2);

        // Prove clones are independent from originals
        System.out.println("\nProving clones are independent objects:");
        System.out.println("  Original report title: " + report.getTitle());
        System.out.println("  Cloned  report title : " + q2Report.getTitle());
        System.out.println("  Same object? " + (report == q2Report)); // false

        // --- DOCUMENT STORE DEMO ---
        System.out.println("\n>>> DOCUMENT STORE: Managing documents <<<");
        DocumentStore store = new DocumentStore();
        store.addDocument(report);
        store.addDocument(invoice);
        store.addDocument(letter);
        store.addDocument(q2Report);
        store.addDocument(invoice2);
        store.addDocument(letter2);

        store.listDocuments();

        System.out.println();
        store.printDocument("Invoice #102");

        // --- PROTOTYPE BEST USE CASE: Mass cloning 100,000 documents ---
        System.out.println("\n============================================================");
        System.out.println(" PROTOTYPE BEST USE CASE: Creating 100,000 documents");
        System.out.println("============================================================");

        int count = 100_000;

        // Approach 1: Using Factory (new object each time)
        long startFactory = System.nanoTime();
        for (int i = 0; i < count; i++) {
            Document doc = DocumentFactory.createDocument("invoice", "Invoice #" + i, "System");
            ((Invoice) doc).setAmount(i * 10.0);
            ((Invoice) doc).setRecipient("Client-" + i);
        }
        long factoryTime = System.nanoTime() - startFactory;

        // Approach 2: Using Prototype (clone from template)
        // Register a fully configured template once
        Invoice template = new Invoice("Template Invoice", "System",
                "Standard invoice content with terms and conditions...",
                0.0, "N/A");
        registry.registerPrototype("bulk-invoice", template);

        long startPrototype = System.nanoTime();
        for (int i = 0; i < count; i++) {
            Document doc = registry.getClone("bulk-invoice");
            doc.setTitle("Invoice #" + i);
            ((Invoice) doc).setAmount(i * 10.0);
            ((Invoice) doc).setRecipient("Client-" + i);
        }
        long prototypeTime = System.nanoTime() - startPrototype;

        System.out.println("\nResults for " + count + " documents:");
        System.out.println("  Factory   (new each time) : " + factoryTime / 1_000_000 + " ms");
        System.out.println("  Prototype (clone template): " + prototypeTime / 1_000_000 + " ms");
        System.out.println();
        if (prototypeTime < factoryTime) {
            double speedup = (double) factoryTime / prototypeTime;
            System.out.printf("  Prototype was %.2fx faster than Factory!%n", speedup);
        } else {
            System.out.println("  Times are similar for these lightweight objects.");
        }
        System.out.println();
        System.out.println("  KEY INSIGHT: Each Document constructor runs expensive");
        System.out.println("  initialization (simulated hash computation, 500 iterations).");
        System.out.println("  Prototype.clone() SKIPS this — it copies the already-computed");
        System.out.println("  result, which is why it is faster at scale.");
        System.out.println();
        System.out.println("  Real-world expensive operations skipped by clone():");
        System.out.println("  - Database lookups to load configuration");
        System.out.println("  - Parsing XML/JSON template files");
        System.out.println("  - Network calls to fetch default values");
        System.out.println("  - Complex mathematical computations");

        System.out.println("\n============================================================");
        System.out.println(" SUMMARY:");
        System.out.println("  - DocumentFactory  : creates documents by type (Factory)");
        System.out.println("  - DocumentPrototypeRegistry: clones templates (Prototype)");
        System.out.println("  - DocumentStore    : stores, finds, lists, prints docs");
        System.out.println("  - Prototype excels when creating many similar objects");
        System.out.println("  These 3 classes replace the single DocumentManagerBefore.");
        System.out.println("============================================================");
    }
}

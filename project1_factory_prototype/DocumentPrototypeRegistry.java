import java.util.HashMap;
import java.util.Map;

/**
 * PROTOTYPE PATTERN: Stores named document prototypes (templates) and
 * produces new instances by cloning them instead of creating from scratch.
 */
public class DocumentPrototypeRegistry {

    private Map<String, Document> prototypes = new HashMap<>();

    public void registerPrototype(String name, Document prototype) {
        prototypes.put(name, prototype);
        System.out.println("Template registered: \"" + name + "\" -> " + prototype);
    }

    public Document getClone(String name) {
        Document prototype = prototypes.get(name);
        if (prototype == null) {
            throw new IllegalArgumentException("No template found with name: " + name);
        }
        return prototype.clone(); // Prototype pattern: clone instead of new
    }

    public boolean hasPrototype(String name) {
        return prototypes.containsKey(name);
    }

    public void listPrototypes() {
        System.out.println("=== Registered Templates ===");
        for (Map.Entry<String, Document> entry : prototypes.entrySet()) {
            System.out.println("  \"" + entry.getKey() + "\" -> " + entry.getValue());
        }
    }
}

/**
 * DRIVER: Demonstrates the Singleton Pattern with a Logger.
 * Multiple objects throughout the application share the same Logger instance.
 */
public class LoggerDemo {

    // Simulates a "UserService" that uses the logger
    static class UserService {
        private Logger logger = Logger.getInstance();

        public void createUser(String name) {
            logger.info("UserService: Creating user '" + name + "'");
            // simulate work...
            logger.debug("UserService: User record inserted into database");
            logger.info("UserService: User '" + name + "' created successfully");
        }

        public void deleteUser(String name) {
            logger.warning("UserService: Deleting user '" + name + "'");
            logger.info("UserService: User '" + name + "' deleted");
        }
    }

    // Simulates an "OrderService" that uses the same logger
    static class OrderService {
        private Logger logger = Logger.getInstance();

        public void placeOrder(String item) {
            logger.info("OrderService: Placing order for '" + item + "'");
            logger.debug("OrderService: Checking inventory...");
            logger.info("OrderService: Order for '" + item + "' placed successfully");
        }

        public void cancelOrder(String item) {
            logger.error("OrderService: Failed to cancel order for '" + item + "' — not found");
        }
    }

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println(" SINGLETON PATTERN: Shared Logger Instance Demo");
        System.out.println("============================================================\n");

        // Get the singleton logger from different places
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Prove it's the same instance
        System.out.println("logger1 == logger2 ? " + (logger1 == logger2)); // true
        System.out.println("logger1 hashCode: " + logger1.hashCode());
        System.out.println("logger2 hashCode: " + logger2.hashCode());
        System.out.println();

        // Use services that internally share the same Logger
        UserService userService = new UserService();
        OrderService orderService = new OrderService();

        userService.createUser("Alice");
        System.out.println();
        orderService.placeOrder("Laptop");
        System.out.println();
        userService.deleteUser("Bob");
        System.out.println();
        orderService.cancelOrder("Phone");

        // Show all logs are in one place
        System.out.println("\n=== All logs collected in singleton Logger ===");
        System.out.println("Total log entries: " + logger1.getLogCount());

        System.out.println("\n=== Filtering: ERROR level only ===");
        for (LogEntry entry : logger1.getEntriesByLevel(LogLevel.ERROR)) {
            System.out.println("  " + entry);
        }

        System.out.println("\n=== Filtering: WARNING level only ===");
        for (LogEntry entry : logger1.getEntriesByLevel(LogLevel.WARNING)) {
            System.out.println("  " + entry);
        }

        System.out.println("\n============================================================");
        System.out.println(" SUMMARY:");
        System.out.println("  - Logger has a private constructor (no external 'new')");
        System.out.println("  - Logger.getInstance() returns the single shared instance");
        System.out.println("  - UserService and OrderService both log to the same Logger");
        System.out.println("  - All log entries are collected in one place");
        System.out.println("============================================================");
    }
}

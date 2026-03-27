import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SINGLETON PATTERN: Only one Logger instance exists in the application.
 * Uses eager initialization (instance created at class loading time).
 */
public class Logger {

    // Eager initialization — thread-safe, simple
    private static final Logger INSTANCE = new Logger();

    private List<LogEntry> entries;

    // Private constructor prevents external instantiation
    private Logger() {
        entries = new ArrayList<>();
    }

    // Global access point
    public static Logger getInstance() {
        return INSTANCE;
    }

    public void log(LogLevel level, String message) {
        LogEntry entry = new LogEntry(level, message);
        entries.add(entry);
        System.out.println(entry);
    }

    public void info(String message)    { log(LogLevel.INFO, message); }
    public void warning(String message) { log(LogLevel.WARNING, message); }
    public void error(String message)   { log(LogLevel.ERROR, message); }
    public void debug(String message)   { log(LogLevel.DEBUG, message); }

    public List<LogEntry> getEntries() {
        return new ArrayList<>(entries);
    }

    public List<LogEntry> getEntriesByLevel(LogLevel level) {
        return entries.stream()
                .filter(e -> e.getLevel() == level)
                .collect(Collectors.toList());
    }

    public void clearLogs() {
        entries.clear();
        System.out.println("All logs cleared.");
    }

    public int getLogCount() {
        return entries.size();
    }
}

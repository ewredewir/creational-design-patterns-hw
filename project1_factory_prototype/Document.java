import java.util.Date;

public abstract class Document implements Cloneable {
    private String title;
    private String author;
    private String content;
    private Date creationDate;
    private String computedHash; // simulates an expensive computed field

    public Document(String title, String author, String content) {
        this.title = title;
        this.author = author;
        this.content = content;
        this.creationDate = new Date();
        this.computedHash = simulateExpensiveInit(); // EXPENSIVE
    }

    /**
     * Simulates expensive initialization: database lookups, file parsing,
     * network calls, complex calculations, etc.
     * Prototype pattern skips this by cloning instead of constructing.
     */
    private String simulateExpensiveInit() {
        long hash = 0;
        for (int i = 0; i < 500; i++) {
            hash += (title + author + content).hashCode() * (i + 1L);
        }
        return Long.toHexString(hash);
    }

    public String getComputedHash() { return computedHash; }

    public abstract String getType();

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }

    @Override
    public Document clone() {
        try {
            Document cloned = (Document) super.clone();
            cloned.creationDate = new Date(); // new creation date for clone
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed", e);
        }
    }

    @Override
    public String toString() {
        return "[" + getType() + "] \"" + title + "\" by " + author;
    }
}

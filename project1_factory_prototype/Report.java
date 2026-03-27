public class Report extends Document {
    private String reportCategory;

    public Report(String title, String author, String content, String reportCategory) {
        super(title, author, content);
        this.reportCategory = reportCategory;
    }

    @Override
    public String getType() { return "Report"; }

    public String getReportCategory() { return reportCategory; }
    public void setReportCategory(String reportCategory) { this.reportCategory = reportCategory; }

    @Override
    public String toString() {
        return super.toString() + " (Category: " + reportCategory + ")";
    }
}

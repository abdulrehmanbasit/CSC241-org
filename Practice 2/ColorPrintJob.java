public class ColorPrintJob extends PrintJob {

    // Constructor
    public ColorPrintJob(String jobId,
                         String documentName,
                         int pages) {

        super(jobId, documentName, pages);
    }

    // Method overriding
    @Override
    public String getType() {
        return "Colour";
    }

    @Override
    public int getCharge() {
        return (15 * getPages()) + 20;
    }
}
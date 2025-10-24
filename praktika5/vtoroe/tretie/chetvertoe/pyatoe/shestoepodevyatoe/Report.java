package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe;

public class Report implements Printable {
    private String reportDetails;

    public Report(String reportDetails) {
        this.reportDetails = reportDetails;
    }

    @Override
    public void print() {
        System.out.println("Печать отчета: " + reportDetails);
    }
}


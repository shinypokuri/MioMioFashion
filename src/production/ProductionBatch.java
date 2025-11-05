package production;

import java.util.Date;

public class ProductionBatch {
    private String batchID;
    private String designID;
    private String status;
    private String scheduledDate;

    public ProductionBatch(String designID) {
        this.batchID = "BATCH-" + System.currentTimeMillis();
        this.designID = designID;
        this.status = "Pending";
        this.scheduledDate = new Date().toString();
    }

    public void scheduleProduction() {
        System.out.println("[Batch] Scheduling batch " + batchID + " for design " + designID + "...");
        status = "Scheduled";
    }

    public String getBatchInfo() {
        return "Batch ID: " + batchID + "\nDesign ID: " + designID + "\nStatus: " + status +
               "\nScheduled Date: " + scheduledDate + "\n\n";
    }

    public String getStatus() {
        return status;
    }

    public String getBatchID() {
        return batchID;
    }
}

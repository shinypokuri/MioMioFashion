package production;

import java.util.Date;

public class ProductionBatch {
    private String batchID;
    private String designID;
    private String status;
    private String scheduledDate;

    private ProductionStage currentStage;
    private String lastUpdated;
    private String inspectionResult;
    private String qualityNotes;

    public ProductionBatch(String designID) {
        this.batchID = "BATCH-" + System.currentTimeMillis();
        this.designID = designID;
        this.status = "Pending";
        this.scheduledDate = new Date().toString();

        this.currentStage = ProductionStage.NOT_STARTED;
        this.lastUpdated = new Date().toString();
    }

    public ProductionBatch(String batchID, String designID) {
        this.batchID = batchID;
        this.designID = designID;
        this.status = "Pending";
        this.scheduledDate = new Date().toString();
        this.currentStage = ProductionStage.NOT_STARTED;
        this.lastUpdated = new Date().toString();
    }

    public String getBatchID() { return batchID; }
    public String getDesignID() { return designID; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public ProductionStage getCurrentStage() { return currentStage; }
    public void setCurrentStage(ProductionStage stage) { 
        this.currentStage = stage; 
        updateTimestamp();
    }
    public String getInspectionResult() { return inspectionResult; }
    public void setInspectionResult(String result) { this.inspectionResult = result; }
    public String getQualityNotes() { return qualityNotes; }
    public void setQualityNotes(String notes) { this.qualityNotes = notes; }

    public void updateTimestamp() {
        this.lastUpdated = new Date().toString();
    }

    public void scheduleProduction() {
        System.out.println("[Batch] Scheduling batch " + batchID + " for design " + designID + "...");
        status = "Scheduled";
    }

    public void updateStage(ProductionStage newStage) {
        this.currentStage = newStage;
        updateTimestamp();
        this.status = newStage == ProductionStage.COMPLETED ? "Completed" : "In Progress";
        System.out.println("[Batch] Stage updated: " + newStage);
    }

    public void recordInspection(String result, String notes) {
        this.inspectionResult = result;
        this.qualityNotes = notes;
        this.status = result.equalsIgnoreCase("pass") ? "Approved for Release" : "Requires Rework";
        updateTimestamp();
        System.out.println("[Batch] Inspection recorded.");
    }

    public String getBatchInfo() {
        return "Batch ID: " + batchID +
               "\nDesign ID: " + designID +
               "\nStatus: " + status +
               "\nScheduled Date: " + scheduledDate +
               "\nCurrent Stage: " + currentStage +
               "\nLast Updated: " + lastUpdated +
               "\nInspection Result: " + inspectionResult +
               "\nQuality Notes: " + qualityNotes +
               "\n\n";
    }

    @Override
    public String toString() {
        return getBatchInfo();
    }
}

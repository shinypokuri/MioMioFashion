package production;

import java.util.*;

public class ProductionSystem implements IProductionSystem {

    private Inventory inventory;
    private FileHandler fileHandler;
    private boolean machineAvailable = true;
    private Scanner scanner = new Scanner(System.in);
    private Map<String, ProductionBatch> batchRecords = new HashMap<>();
    private static final Set<String> VALID_IDS = Set.of("D001", "D002", "D003", "D004", "D005");

    public ProductionSystem() {
        this.inventory = new Inventory();
        this.fileHandler = new FileHandler();
    }

    @Override
    public boolean validateDesign(String designID) {
        return VALID_IDS.contains(designID);
    }

    public ProductionBatch createBatch(String designID) {
        if (!validateDesign(designID)) return null;

        String batchId = "BATCH-" + System.currentTimeMillis();
        ProductionBatch batch = new ProductionBatch(batchId, designID);
        batchRecords.put(batchId, batch);
        return batch;
    }

    @Override
    public void requestBatchCreation(String designID) {
        if (!validateDesign(designID)) {
            System.out.println("[System] Invalid design ID! Cannot create batch.");
            return;
        }

        System.out.print("[System] Is machine available? (yes/no): ");
        machineAvailable = scanner.nextLine().trim().equalsIgnoreCase("yes");

        if (!machineAvailable) {
            queueBatchForLater(designID);
            return; 
        }

        // NEW: get design requirements
       Design design = new DesignCatalog().getDesign(designID);

    // NEW: consume materials
    if (!inventory.consumeMaterials(design.getMaterialRequirements())) {
        System.out.println("[System] Not enough materials.");
        return;
    }

        // Create batch
        ProductionBatch batch = createBatch(designID);
        batch.scheduleProduction();
        inventory.updateMaterialsFile();

        System.out.println("[System] Batch created successfully!");
        System.out.println(batch);
    }

    @Override
    public void queueBatchForLater(String designID) {
        System.out.println("[System] Machine unavailable. Queueing batch...");
        fileHandler.write("batchQueue.txt",
                "Queued batch for design: " + designID + "\n",
                true);
        System.out.println("[System] Batch queued successfully.");
    }

    @Override
    public void updateBatchProgress(String batchID) {
        ProductionBatch batch = batchRecords.get(batchID);

        if (batch == null) {
            System.out.println("ERROR: Batch record not found!");

            String report = "=== Batch Record Error Report ===\n";
            report += "Timestamp: " + new Date() + "\n";
            report += "Entered Batch ID: " + batchID + "\n";
            report += "Description: Update progress failed because the batch does not exist.\n\n";

            fileHandler.write("BatchRecordErrorReport.txt", report, true);
            return;
        }

        ProductionStage currentStage = batch.getCurrentStage();

        ProductionStage.printStages();
        System.out.println("Current stage: " + currentStage);
        System.out.print("Select the next stage number: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("[System] Invalid input. Must be a number.");
            return;
        }

        ProductionStage newStage = ProductionStage.fromNumber(choice);
        if (newStage == null) {
            System.out.println("[System] Invalid stage selection.");
            return;
        }

        // Prevent backward movement
        if (newStage.ordinal() < currentStage.ordinal()) {
            System.out.println("[System] Cannot move backwards in production.");
            System.out.println("Allowed next stages:");
            for (int i = currentStage.ordinal() + 1; i < ProductionStage.values().length; i++) {
                System.out.println(" - " + ProductionStage.values()[i]);
            }
            return;
       }

       batch.setCurrentStage(newStage);
       batch.updateTimestamp();

        if (newStage == ProductionStage.COMPLETED) {
            batch.setStatus("Completed");
        } else {
            batch.setStatus("In Progress");
        }

        fileHandler.write("batchProgress.txt", "Updated " + batchID + " -> Stage: " + newStage + "\n", true);
        System.out.println("[System] Batch stage updated successfully");
    }


    @Override
    public void inspectBatch(String batchID) {
        ProductionBatch batch = batchRecords.get(batchID);

        if (batch == null) {
            System.out.println("[System] Batch record missing or corrupt!");

            String report = "=== Batch Record Error Report ===\n";
            report += "Timestamp: " + new Date() + "\n";
            report += "Batch ID: " + batchID + "\n";
            report += "Description: Attempted inspection but batch record does not exist.\n\n";

            fileHandler.write("BatchRecordErrorReport.txt", report, true);
            return;
        }

        // Only completed batches may be inspected
        if (batch.getCurrentStage() != ProductionStage.COMPLETED) {
            System.out.println("[System] Inspection allowed only for COMPLETED batches.");
            System.out.println("Current stage: " + batch.getCurrentStage());
            return;
        }

        String result;
        do {
            System.out.print("Enter inspection result (Pass/Fail): ");
            result = scanner.nextLine().trim().toLowerCase();
            if (!result.equals("pass") && !result.equals("fail")) {
                System.out.println("[System] Invalid input. Must be 'Pass' or 'Fail'.");
            }
        } while (!result.equals("pass") && !result.equals("fail"));

        System.out.print("Enter quality notes (optional): ");
        String notes = scanner.nextLine().trim();

        // Apply inspection results
        batch.setInspectionResult(result.equals("pass") ? "Pass" : "Fail");
        batch.setQualityNotes(notes.isEmpty() ? (result.equals("pass") ? "Approved" : "Requires Rework") : notes);
        batch.setStatus(result.equals("pass") ? "Approved for Release" : "Requires Rework");

        batch.updateTimestamp();

        fileHandler.write("inspectionLog.txt",
            "Inspection Batch: " + batchID +
            "\nResult: " + result +
            "\nNotes: " + notes +
            "\nTimestamp: " + new Date() + "\n\n",
            true);

        System.out.println("[System] Inspection recorded successfully.");
    }

    public ProductionBatch getBatchById(String batchID) {
        return batchRecords.get(batchID);
    }

    public List<ProductionBatch> getAllBatches() {
        return new ArrayList<>(batchRecords.values());
    }

    public void saveAllBatchesToFile() {
        StringBuilder sb = new StringBuilder();

        for (ProductionBatch batch : batchRecords.values()) {
            sb.append(batch.toString()).append("\n");
        }

        fileHandler.write("batch.txt", sb.toString(), false); 
    }

    public Inventory getInventory() {
        return inventory;
    }
    
}

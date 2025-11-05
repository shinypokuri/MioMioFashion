package production;

import production.*;
import java.util.*;

public class ProductionSystem implements IProductionSystem {
    private Inventory inventory;
    private FileHandler fileHandler;
    private boolean machineAvailable = true;
    private Scanner scanner = new Scanner(System.in);

    public ProductionSystem() {
        this.inventory = new Inventory();
        this.fileHandler = new FileHandler();
    }

    @Override
    public boolean validateDesign(String designID) {
        System.out.println("[System] Validating design " + designID + "...");
        // Valid design ID starts with "D"
        boolean valid = designID.toUpperCase().startsWith("D");
        System.out.println(valid ? "[System] Design validation successful." : "[System] Invalid design ID!");
        return valid;
    }

    @Override
    public void requestBatchCreation(String designID) {
        if (!validateDesign(designID)) return;

        System.out.print("[System] Is machine available? (yes/no): ");
        String input = scanner.nextLine().trim().toLowerCase();
        machineAvailable = input.equals("yes");

        if (!machineAvailable) {
            queueBatchForLater(designID);
            return;
        }

        boolean materialsAvailable = inventory.checkMaterialAvailability(designID);
        if (!materialsAvailable) {
            inventory.generateShortageReport(designID);
            return;
        }

        ProductionBatch batch = new ProductionBatch(designID);
        batch.scheduleProduction();

        inventory.updateMaterialsFile();
        fileHandler.write("batch.txt", batch.getBatchInfo(), true);

        System.out.println("[System] Batch creation completed successfully!");
        System.out.println(batch.getBatchInfo());
    }

    @Override
    public void queueBatchForLater(String designID) {
        System.out.println("[System] Machine unavailable. Queueing batch for later production...");
        fileHandler.write("batchQueue.txt", "Queued batch for design: " + designID + "\n", true);
        System.out.println("[System] Batch queued successfully.");
    }
}

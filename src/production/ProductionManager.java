package production;

import java.util.Scanner;
import java.util.List;

public class ProductionManager {

    private ProductionSystem system;
    private Scanner sc;

    public ProductionManager(ProductionSystem system) {
        this.system = system;
        this.sc = new Scanner(System.in); 
    }

    public void displayMenu() {
        int choice = 0;

        do {
            System.out.println("\n===== PRODUCTION MANAGER MENU =====");
            System.out.println("1. Create New Production Batch");
            System.out.println("2. Update Batch Progress");
            System.out.println("3. Inspect Completed Batch");
            System.out.println("4. View All Batches");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[System] Invalid input. Enter a number 1-5.");
                continue;
            }

            switch (choice) {
                case 1 -> createNewBatch();
                case 2 -> updateBatchProgressUI();
                case 3 -> inspectCompletedBatchUI();
                case 4 -> viewAllBatches();
                case 5 -> System.out.println("[System] Exiting Production Manager menu.");
                default -> System.out.println("[System] Invalid option. Choose 1-5.");
            }

        } while (choice != 5);
    }

    private void createNewBatch() {
        System.out.print("Enter approved design ID (e.g., D001): ");
        String designId = sc.nextLine().trim();
        system.requestBatchCreation(designId);
    }

    private void updateBatchProgressUI() {
        System.out.print("Enter Batch ID to update: ");
        String batchId = sc.nextLine().trim();
        system.updateBatchProgress(batchId); 
    }

    private void inspectCompletedBatchUI() {
        System.out.print("Enter Batch ID to inspect: ");
        String batchId = sc.nextLine().trim();
        system.inspectBatch(batchId); 
    }

    private void viewAllBatches() {
        List<ProductionBatch> allBatches = system.getAllBatches();

        if (allBatches.isEmpty()) {
            System.out.println("[System] No batches available.");
            return;
        }

        system.saveAllBatchesToFile();

        System.out.println("\n===== ALL BATCHES =====");
        for (ProductionBatch batch : allBatches) {
            System.out.println(batch);
        }
    }
}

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
            System.out.println("5. Inventory Management");
            System.out.println("6. Exit");
            System.out.print("Select an option: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[System] Invalid input. Enter a number 1-6.");
                continue;
            }

            switch (choice) {
                case 1 -> createNewBatch();
                case 2 -> updateBatchProgressUI();
                case 3 -> inspectCompletedBatchUI();
                case 4 -> viewAllBatches();
                case 5 -> inventoryMenu();
                case 6 -> System.out.println("[System] Exiting Production Manager menu.");
                default -> System.out.println("[System] Invalid option.");
            }

        } while (choice != 6);
    }

    private void inventoryMenu() {
        int choice = 0;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Replenish Material");
            System.out.println("2. View Materials List");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("[System] Invalid input.");
                continue;
            }

            switch (choice) {
                case 1 -> replenishMaterialUI();
                case 2 -> viewMaterials();
                case 3 -> System.out.println("[System] Returning to main menu.");
                default -> System.out.println("[System] Invalid option.");
            }

        } while (choice != 3);
    }

    private void createNewBatch() {
        System.out.print("Enter approved design ID (D001 - D005): ");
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


    private void replenishMaterialUI() {
    System.out.print("Enter material name to replenish: ");
    String name = sc.nextLine().trim();

    Material target = null;
    for (Material m : system.getInventory().getMaterials()) {
        if (m.getName().equalsIgnoreCase(name)) {
            target = m;
            break;
        }
    }

    if (target == null) {
        System.out.println("[Inventory] Material not found!");
        System.out.println("[System] Replenishment failed.");
        return;
    }

    System.out.println("[Inventory] Current quantity of " 
                       + target.getName() + ": " 
                       + target.getQuantity() + " units.");

    int qty = 0;
    while (true) {
        System.out.print("Enter quantity to add: ");
        String input = sc.nextLine().trim();

        try {
            qty = Integer.parseInt(input);

            if (qty <= 0) {
                System.out.println("[System] Quantity must be a positive number.");
                continue;
            }

            break;

        } catch (NumberFormatException e) {
            System.out.println("[System] Invalid number. Enter a positive whole number.");
        }
    }

    boolean success = system.getInventory().replenishMaterial(name, qty);

    if (!success) {
        System.out.println("[System] Replenishment failed.");
    }
}


    private void viewMaterials() {
        List<Material> materials = system.getInventory().getMaterials();
        System.out.println("\n===== MATERIALS LIST =====");
        for (Material m : materials) {
            System.out.println(" - " + m.getName() + ": " + m.getQuantity());
        }
    }
}

package production;

import java.util.Scanner;

public class ProductionManager {
    private ProductionSystem system;

    public ProductionManager(ProductionSystem system) {
        this.system = system;
    }

    public void initiateBatchCreation() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== PRODUCTION DEPARTMENT =====");
        System.out.print("Enter approved design ID to manufacture (e.g., D001): ");
        String designID = sc.nextLine();
        System.out.println("\n[Manager] Initiating batch creation for design " + designID + "...");
        system.requestBatchCreation(designID);
    }
}

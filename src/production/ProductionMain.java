package production;

public class ProductionMain {
    public static void main(String[] args) {

        System.out.println("===== MIOMIO PRODUCTION SYSTEM TEST =====");

        // Create the system + manager
        ProductionSystem system = new ProductionSystem();
        ProductionManager manager = new ProductionManager(system);

        // Launch the interactive menu
        manager.displayMenu();

        System.out.println("===== PRODUCTION SYSTEM CLOSED =====");
    }
}

/*
case 2:
            System.out.println("\n--- Production Department ---");
            production.ProductionSystem productionSystem = new production.ProductionSystem();
            production.ProductionManager productionManager = new production.ProductionManager(productionSystem);
            productionManager.displayMenu();  // launch the full Production menu
            break;
*/

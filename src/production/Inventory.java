package production;

import production.IInventory;
import java.util.*;

public class Inventory implements IInventory {
    private List<Material> materials;
    private FileHandler fileHandler;

    public Inventory() {
        this.fileHandler = new FileHandler();
        this.materials = new ArrayList<>();
        loadMaterials();
    }

    private void loadMaterials() {
        List<String> lines = fileHandler.read("materials.txt");
        if (lines.isEmpty()) {
            // Default data if no file exists
            materials.add(new Material("Cotton", 100));
            materials.add(new Material("Silk", 50));
            materials.add(new Material("Denim", 80));
            System.out.println("[Inventory] Loaded default materials list.");
        } else {
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    materials.add(new Material(parts[0], Integer.parseInt(parts[1])));
                }
            }
            System.out.println("[Inventory] Loaded materials from file.");
        }
    }

    @Override
    public boolean checkMaterialAvailability(String designID) {
        System.out.println("[Inventory] Checking materials for design " + designID + "...");
        for (Material m : materials) {
            if (m.getQuantity() < 20) {
                System.out.println(" - " + m.getName() + " is low (" + m.getQuantity() + " units).");
                return false;
            }
        }
        System.out.println("[Inventory] All required materials are available.");
        return true;
    }

    @Override
    public void updateMaterialsFile() {
        for (Material m : materials) m.reduceQuantity(10); // Simulate usage
        StringBuilder sb = new StringBuilder();
        for (Material m : materials) {
            sb.append(m.getName()).append(",").append(m.getQuantity()).append("\n");
        }
        fileHandler.write("materials.txt", sb.toString(), false);
        System.out.println("[Inventory] Materials file updated.");
    }

    @Override
    public void generateShortageReport(String designID) {
        String report = "Material Shortage Report for Design: " + designID + "\n";
        report += "Generated on: " + new Date() + "\n\n";
        for (Material m : materials) {
            if (m.getQuantity() < 20) {
                report += " - " + m.getName() + ": " + m.getQuantity() + " units remaining\n";
            }
        }
        fileHandler.write("MaterialShortageReport.txt", report, false);
        System.out.println("[Inventory] Material Shortage Report generated.");
    }

    @Override
    public List<Material> getMaterials() {
        return materials;
    }
}

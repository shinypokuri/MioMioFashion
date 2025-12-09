package production;

import java.util.List;
import production.Material;

public interface IInventory {
    boolean checkMaterialAvailability(String designID);
    void updateMaterialsFile();
    void generateShortageReport(String designID);
    List<Material> getMaterials();
    boolean replenishMaterial(String name, int quantity);
}

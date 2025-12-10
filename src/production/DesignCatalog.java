package production;

import java.util.*;

public class DesignCatalog {

    private Map<String, Design> designs = new HashMap<>();

    public DesignCatalog() {
        designs.put("D001", new Design("D001", 
                Map.of("Cotton", 10, "Denim", 5)));

        designs.put("D002", new Design("D002", 
                Map.of("Silk", 12, "Rayon", 6)));

        designs.put("D003", new Design("D003", 
                Map.of("Denim", 15, "Polyester", 8)));

        designs.put("D004", new Design("D004",
                Map.of("Cotton", 8, "Linen", 5)));

        designs.put("D005", new Design("D005",
                Map.of("Polyester", 13, "Rayon", 9)));
    }

    public Design getDesign(String id) {
        return designs.get(id.toUpperCase());
    }
}

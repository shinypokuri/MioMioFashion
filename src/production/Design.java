package production;

import java.util.Map;

public class Design {
    private String id;
    private Map<String, Integer> materialRequirements; // per batch

    public Design(String id, Map<String, Integer> materialRequirements) {
        this.id = id;
        this.materialRequirements = materialRequirements;
    }

    public String getId() { return id; }
    public Map<String, Integer> getMaterialRequirements() { return materialRequirements; }
}

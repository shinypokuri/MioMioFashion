import java.util.ArrayList;
import java.util.List;

public class Designer {
    private String designerID;
    private String name;
    private String specialization;
    private String email;
    private List<String> collectionIDs;

    public Designer(String designerID, String name, String specialization, String email) {
        this.designerID = designerID;
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.collectionIDs = new ArrayList<>();
    }

    public String getDesignerID() {
        return designerID;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getCollectionIDs() {
        return collectionIDs;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void addCollection(String collectionID) {
        if (!collectionIDs.contains(collectionID)) {
            collectionIDs.add(collectionID);
        }
    }
}
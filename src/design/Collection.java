import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Collection {
    private String collectionID;
    private String collectionName;
    private String season;
    private String designTheme;
    private String priceTier;
    private String status;
    private LocalDate creationDate;
    private String designerID;
    private List<String> productIDs;

    public Collection(String collectionID, String collectionName, String season, 
                     String designTheme, String priceTier, String designerID) {
        this.collectionID = collectionID;
        this.collectionName = collectionName;
        this.season = season;
        this.designTheme = designTheme;
        this.priceTier = priceTier;
        this.designerID = designerID;
        this.status = "Draft";
        this.creationDate = LocalDate.now();
        this.productIDs = new ArrayList<>();
    }

   
    public String getCollectionID() { return collectionID; }
    public String getCollectionName() { return collectionName; }
    public String getSeason() { return season; }
    public String getDesignTheme() { return designTheme; }
    public String getPriceTier() { return priceTier; }
    public String getStatus() { return status; }
    public LocalDate getCreationDate() { return creationDate; }
    public String getDesignerID() { return designerID; }
    public List<String> getProductIDs() { return productIDs; }

    
    public void setCollectionName(String collectionName) { this.collectionName = collectionName; }
    public void setSeason(String season) { this.season = season; }
    public void setDesignTheme(String designTheme) { this.designTheme = designTheme; }
    public void setPriceTier(String priceTier) { this.priceTier = priceTier; }
    public void setStatus(String status) { this.status = status; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }

    public void addProduct(String productID) {
        if (!productIDs.contains(productID)) {
            productIDs.add(productID);
        }
    }

    public void removeProduct(String productID) {
        productIDs.remove(productID);
    }

    public boolean validate() {
        return collectionID != null && !collectionID.isEmpty() &&
               collectionName != null && !collectionName.isEmpty() &&
               season != null && !season.isEmpty() &&
               designTheme != null && !designTheme.isEmpty() &&
               priceTier != null && !priceTier.isEmpty();
    }

    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append("COLLECTION_START\n");
        sb.append("CollectionID:").append(collectionID).append("\n");
        sb.append("CollectionName:").append(collectionName).append("\n");
        sb.append("Season:").append(season).append("\n");
        sb.append("DesignTheme:").append(designTheme).append("\n");
        sb.append("PriceTier:").append(priceTier).append("\n");
        sb.append("Status:").append(status).append("\n");
        sb.append("CreationDate:").append(creationDate).append("\n");
        sb.append("DesignerID:").append(designerID).append("\n");
        sb.append("ProductIDs:").append(String.join(",", productIDs)).append("\n");
        sb.append("COLLECTION_END\n");
        return sb.toString();
    }
}
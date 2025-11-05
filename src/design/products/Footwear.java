package design.products;
import java.util.ArrayList;
import java.util.List;

public class Footwear extends Product {
    private String shoeType;
    private String materialType;
    private String heelHeight;
    private String soleType;
    private List<String> sizes;

    public Footwear(String productID, String productName, String description, 
                    double basePrice, String collectionID, String shoeType, 
                    String materialType, String heelHeight, String soleType) {
        super(productID, productName, "Footwear", description, basePrice, collectionID);
        this.shoeType = shoeType;
        this.materialType = materialType;
        this.heelHeight = heelHeight;
        this.soleType = soleType;
        this.sizes = new ArrayList<>();
    }

    public String getShoeType() { return shoeType; }
    public String getmaterialType() { return materialType; }
    public String getHeelHeight() { return heelHeight; }
    public String getSoleType() { return soleType; }
    public List<String> getSizes() { return sizes; }

    
    public void setShoeType(String shoeType) { this.shoeType = shoeType; }
    public void setmaterialType(String materialType) { this.materialType = materialType; }
    public void setHeelHeight(String heelHeight) { this.heelHeight = heelHeight; }
    public void setSoleType(String soleType) { this.soleType = soleType; }

    public void addSize(String size) {
        if (!sizes.contains(size)) {
            sizes.add(size);
        }
    }

    @Override
    public boolean validate() {
        return productID != null && !productID.isEmpty() &&
               productName != null && !productName.isEmpty() &&
               shoeType != null && !shoeType.isEmpty() &&
               materialType != null && !materialType.isEmpty() &&
               !sizes.isEmpty() &&
               basePrice > 0;
    }

    @Override
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PRODUCT_START\n");
        sb.append("ProductID:").append(productID).append("\n");
        sb.append("ProductType:Footwear\n");
        sb.append("ProductName:").append(productName).append("\n");
        sb.append("Description:").append(description).append("\n");
        sb.append("BasePrice:").append(basePrice).append("\n");
        sb.append("CollectionID:").append(collectionID).append("\n");
        sb.append("ShoeType:").append(shoeType).append("\n");
        sb.append("materialType:").append(materialType).append("\n");
        sb.append("HeelHeight:").append(heelHeight).append("\n");
        sb.append("SoleType:").append(soleType).append("\n");
        sb.append("Sizes:").append(String.join(",", sizes)).append("\n");
        sb.append("MaterialIDs:").append(String.join(",", materials)).append("\n");
        sb.append("PRODUCT_END\n");
        return sb.toString();
    }
}
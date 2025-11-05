package design.products;
import java.util.ArrayList;
import java.util.List;

public class Garment extends Product {
    private String garmentType;
    private String fabricType;
    private List<String> colors;
    private List<String> sizes;
    private String embellishments;

    public Garment(String productID, String productName, String description, 
                   double basePrice, String collectionID, String garmentType, 
                   String fabricType, String embellishments) {
        super(productID, productName, "Garment", description, basePrice, collectionID);
        this.garmentType = garmentType;
        this.fabricType = fabricType;
        this.embellishments = embellishments;
        this.colors = new ArrayList<>();
        this.sizes = new ArrayList<>();
    }

  
    public String getGarmentType() { return garmentType; }
    public String getFabricType() { return fabricType; }
    public List<String> getColors() { return colors; }
    public List<String> getSizes() { return sizes; }
    public String getEmbellishments() { return embellishments; }

  
    public void setGarmentType(String garmentType) { this.garmentType = garmentType; }
    public void setFabricType(String fabricType) { this.fabricType = fabricType; }
    public void setEmbellishments(String embellishments) { this.embellishments = embellishments; }

    public void addColor(String color) {
        if (!colors.contains(color)) {
            colors.add(color);
        }
    }

    public void addSize(String size) {
        if (!sizes.contains(size)) {
            sizes.add(size);
        }
    }

    @Override
    public boolean validate() {
        return productID != null && !productID.isEmpty() &&
               productName != null && !productName.isEmpty() &&
               garmentType != null && !garmentType.isEmpty() &&
               fabricType != null && !fabricType.isEmpty() &&
               !colors.isEmpty() && !sizes.isEmpty() &&
               basePrice > 0;
    }

    @Override
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PRODUCT_START\n");
        sb.append("ProductID:").append(productID).append("\n");
        sb.append("ProductType:Garment\n");
        sb.append("ProductName:").append(productName).append("\n");
        sb.append("Description:").append(description).append("\n");
        sb.append("BasePrice:").append(basePrice).append("\n");
        sb.append("CollectionID:").append(collectionID).append("\n");
        sb.append("GarmentType:").append(garmentType).append("\n");
        sb.append("FabricType:").append(fabricType).append("\n");
        sb.append("Colors:").append(String.join(",", colors)).append("\n");
        sb.append("Sizes:").append(String.join(",", sizes)).append("\n");
        sb.append("Embellishments:").append(embellishments).append("\n");
        sb.append("MaterialIDs:").append(String.join(",", materials)).append("\n");
        sb.append("PRODUCT_END\n");
        return sb.toString();
    }
}
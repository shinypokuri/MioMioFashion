package design.products;
//import products.Product;

public class Accessory extends Product {
    private String accessoryType;
    private String primaryMaterial;
    private String hardwareFinish;
    private String dimensions;

    public Accessory(String productID, String productName, String description, 
                     double basePrice, String collectionID, String accessoryType, 
                     String primaryMaterial, String hardwareFinish, String dimensions) {
        super(productID, productName, "Accessory", description, basePrice, collectionID);
        this.accessoryType = accessoryType;
        this.primaryMaterial = primaryMaterial;
        this.hardwareFinish = hardwareFinish;
        this.dimensions = dimensions;
    }

    public String getAccessoryType() { return accessoryType; }
    public String getPrimaryMaterial() { return primaryMaterial; }
    public String getHardwareFinish() { return hardwareFinish; }
    public String getDimensions() { return dimensions; }

    public void setAccessoryType(String accessoryType) { this.accessoryType = accessoryType; }
    public void setPrimaryMaterial(String primaryMaterial) { this.primaryMaterial = primaryMaterial; }
    public void setHardwareFinish(String hardwareFinish) { this.hardwareFinish = hardwareFinish; }
    public void setDimensions(String dimensions) { this.dimensions = dimensions; }

    @Override
    public boolean validate() {
        return productID != null && !productID.isEmpty() &&
               productName != null && !productName.isEmpty() &&
               accessoryType != null && !accessoryType.isEmpty() &&
               primaryMaterial != null && !primaryMaterial.isEmpty() &&
               basePrice > 0;
    }

    @Override
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PRODUCT_START\n");
        sb.append("ProductID:").append(productID).append("\n");
        sb.append("ProductType:Accessory\n");
        sb.append("ProductName:").append(productName).append("\n");
        sb.append("Description:").append(description).append("\n");
        sb.append("BasePrice:").append(basePrice).append("\n");
        sb.append("CollectionID:").append(collectionID).append("\n");
        sb.append("AccessoryType:").append(accessoryType).append("\n");
        sb.append("PrimaryMaterial:").append(primaryMaterial).append("\n");
        sb.append("HardwareFinish:").append(hardwareFinish).append("\n");
        sb.append("Dimensions:").append(dimensions).append("\n");
        sb.append("MaterialIDs:").append(String.join(",", materials)).append("\n");
        sb.append("PRODUCT_END\n");
        return sb.toString();
    }
}
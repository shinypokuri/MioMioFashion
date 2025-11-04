package design;

import java.util.ArrayList;
import java.util.List;

public abstract class Product {
    protected String productID;
    protected String productName;
    protected String category;
    protected String description;
    protected double basePrice;
    protected String collectionID;
    protected List<String> materialIDs;

    public Product(String productID, String productName, String category, 
                   String description, double basePrice, String collectionID) {
        this.productID = productID;
        this.productName = productName;
        this.category = category;
        this.description = description;
        this.basePrice = basePrice;
        this.collectionID = collectionID;
        this.materialIDs = new ArrayList<>();
    }

   
    public String getProductID() { return productID; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public double getBasePrice() { return basePrice; }
    public String getCollectionID() { return collectionID; }
    public List<String> getMaterialIDs() { return materialIDs; }

  
    public void setProductName(String productName) { this.productName = productName; }
    public void setDescription(String description) { this.description = description; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public void addMaterial(String materialID) {
        if (!materialIDs.contains(materialID)) {
            materialIDs.add(materialID);
        }
    }

    // Abstract methods 
    public abstract boolean validate();
    public abstract String toFileString();
}


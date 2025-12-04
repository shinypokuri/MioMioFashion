import java.util.HashMap;
import java.util.List;
import java.util.Map;

import interfaces.IProductManager;
import interfaces.IFileStorage;
import products.Accessory;
import products.Footwear;
import products.Fragrance;
import products.Garment;
import products.Product;

public class ProductManager implements IProductManager {
    private IFileStorage fileStorage;
    private Map<String, Product> productCache;
    private int productCounter;

    public ProductManager(IFileStorage fileStorage) {
        this.fileStorage = fileStorage;
        this.productCache = new HashMap<>();
        this.productCounter = 1;
        loadAllProducts();
    }

    public String generateProductID() {
        String newID = String.format("P%03d", productCounter++);
        // Ensure we don't generate an ID that already exists
        while (productCache.containsKey(newID) || fileStorage.fileExists("products/" + newID + ".txt")) {
            newID = String.format("P%03d", productCounter++);
        }
        return newID;
    }
    
    private void updateProductCounter() {
        int maxCounter = 0;
        for (String id : productCache.keySet()) {
            if (id.startsWith("P") && id.length() == 4) {
                try {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > maxCounter) {
                        maxCounter = num;
                    }
                } catch (NumberFormatException e) {
                    // Ignore invalid IDs
                }
            }
        }
        // Also check files
        List<String> files = fileStorage.listFiles("products");
        for (String filename : files) {
            if (filename.endsWith(".txt")) {
                String id = filename.substring(0, filename.length() - 4);
                if (id.startsWith("P") && id.length() == 4) {
                    try {
                        int num = Integer.parseInt(id.substring(1));
                        if (num > maxCounter) {
                            maxCounter = num;
                        }
                    } catch (NumberFormatException e) {
                        // Ignore invalid IDs
                    }
                }
            }
        }
        productCounter = maxCounter + 1;
    }

    @Override
    public String createProduct(String type, String collectionID, Map<String, Object> details) {
        String productID = generateProductID();
        Product product = null;

        switch (type.toLowerCase()) {
            case "garment":
                product = createGarment(productID, collectionID, details);
                break;
            case "accessory":
                product = createAccessory(productID, collectionID, details);
                break;
            case "footwear":
                product = createFootwear(productID, collectionID, details);
                break;
            case "fragrance":
                product = createFragrance(productID, collectionID, details);
                break;
            default:
                System.err.println("Invalid product type: " + type);
                return null;
        }

        if (product != null && product.validate()) {
            productCache.put(productID, product);
            return productID;
        } else {
            if (product == null) {
                System.err.println("Product validation failed: Could not create product object");
            } else {
                System.err.println("Product validation failed: Product does not meet required criteria");
            }
            return null;
        }
    }

    private Garment createGarment(String productID, String collectionID, Map<String, Object> details) {
        Garment garment = new Garment(
            productID,
            (String) details.get("productName"),
            (String) details.get("description"),
            (Double) details.get("basePrice"),
            collectionID,
            (String) details.get("garmentType"),
            (String) details.get("fabricType"),
            (String) details.get("embellishments")
        );

        if (details.containsKey("colors")) {
            @SuppressWarnings("unchecked")
            List<String> colors = (List<String>) details.get("colors");
            for (String color : colors) {
                garment.addColor(color.trim());
            }
        }

        if (details.containsKey("sizes")) {
            @SuppressWarnings("unchecked")
            List<String> sizes = (List<String>) details.get("sizes");
            for (String size : sizes) {
                garment.addSize(size.trim());
            }
        }

        if (details.containsKey("materials")) {
            @SuppressWarnings("unchecked")
            List<String> materials = (List<String>) details.get("materials");
            for (String material : materials) {
                garment.addMaterial(material.trim());
            }
        }

        return garment;
    }

    private Accessory createAccessory(String productID, String collectionID, Map<String, Object> details) {
        Accessory accessory = new Accessory(
            productID,
            (String) details.get("productName"),
            (String) details.get("description"),
            (Double) details.get("basePrice"),
            collectionID,
            (String) details.get("accessoryType"),
            (String) details.get("primaryMaterial"),
            (String) details.get("hardwareFinish"),
            (String) details.get("dimensions")
        );

        if (details.containsKey("materials")) {
            @SuppressWarnings("unchecked")
            List<String> materials = (List<String>) details.get("materials");
            for (String material : materials) {
                accessory.addMaterial(material.trim());
            }
        }

        return accessory;
    }

    private Footwear createFootwear(String productID, String collectionID, Map<String, Object> details) {
        Footwear footwear = new Footwear(
            productID,
            (String) details.get("productName"),
            (String) details.get("description"),
            (Double) details.get("basePrice"),
            collectionID,
            (String) details.get("shoeType"),
            (String) details.get("leatherType"),
            (String) details.get("heelHeight"),
            (String) details.get("soleType")
        );

        if (details.containsKey("sizes")) {
            @SuppressWarnings("unchecked")
            List<String> sizes = (List<String>) details.get("sizes");
            for (String size : sizes) {
                footwear.addSize(size.trim());
            }
        }

        if (details.containsKey("materials")) {
            @SuppressWarnings("unchecked")
            List<String> materials = (List<String>) details.get("materials");
            for (String material : materials) {
                footwear.addMaterial(material.trim());
            }
        }

        return footwear;
    }

    private Fragrance createFragrance(String productID, String collectionID, Map<String, Object> details) {
        Fragrance fragrance = new Fragrance(
            productID,
            (String) details.get("productName"),
            (String) details.get("description"),
            (Double) details.get("basePrice"),
            collectionID,
            (String) details.get("scentFamily"),
            (String) details.get("concentration"),
            (String) details.get("bottleDesign")
        );

        if (details.containsKey("topNotes")) {
            @SuppressWarnings("unchecked")
            List<String> topNotes = (List<String>) details.get("topNotes");
            for (String note : topNotes) {
                fragrance.addTopNote(note.trim());
            }
        }

        if (details.containsKey("middleNotes")) {
            @SuppressWarnings("unchecked")
            List<String> middleNotes = (List<String>) details.get("middleNotes");
            for (String note : middleNotes) {
                fragrance.addMiddleNote(note.trim());
            }
        }

        if (details.containsKey("baseNotes")) {
            @SuppressWarnings("unchecked")
            List<String> baseNotes = (List<String>) details.get("baseNotes");
            for (String note : baseNotes) {
                fragrance.addBaseNote(note.trim());
            }
        }

        if (details.containsKey("materials")) {
            @SuppressWarnings("unchecked")
            List<String> materials = (List<String>) details.get("materials");
            for (String material : materials) {
                fragrance.addMaterial(material.trim());
            }
        }

        return fragrance;
    }

    @Override
    public boolean saveProduct(String productID) {
        Product product = productCache.get(productID);
        if (product == null) {
            System.err.println("Product not found in cache: " + productID);
            System.err.println("Available products in cache: " + productCache.keySet());
            return false;
        }

        String filename = "products/" + productID + ".txt";
        String fileContent = product.toFileString();
        
        if (fileContent == null || fileContent.isEmpty()) {
            System.err.println("Error: Product toFileString() returned null or empty for: " + productID);
            return false;
        }
        
        System.out.println("Attempting to save product " + productID + " to " + filename);
        boolean result = fileStorage.writeToFile(filename, fileContent);
        
        if (result) {
            System.out.println("Successfully saved product file: " + filename);
        } else {
            System.err.println("Failed to save product file: " + filename);
        }
        
        return result;
    }

    @Override
    public Product getProduct(String productID) {
        if (productCache.containsKey(productID)) {
            return productCache.get(productID);
        }
        // Try to load from file if not in cache
        return loadProduct(productID);
    }
    

    @Override
public Product loadProduct(String productID) {
    if (productCache.containsKey(productID)) {
        return productCache.get(productID);
    }
    
    String filename = "products/" + productID + ".txt";
    String content = fileStorage.readFromFile(filename);
    
    if (content == null || content.isEmpty()) {
        System.err.println("Product file not found: " + filename);
        return null;
    }
    
    Product product = parseProductFromFile(content);
    if (product != null) {
        productCache.put(productID, product);
        System.out.println("Product loaded from file: " + filename);
        return product;
    }
    
    return null;
}

private Product parseProductFromFile(String content) {
    try {
        String[] lines = content.split("\n");
        String productID = null;
        String productType = null;
        String productName = null;
        String description = null;
        double basePrice = 0.0;
        String collectionID = null;
        Map<String, String> fields = new HashMap<>();
        Map<String, List<String>> listFields = new HashMap<>();
        
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty() || line.equals("PRODUCT_START") || line.equals("PRODUCT_END")) {
                continue;
            }
            
            int colonIndex = line.indexOf(':');
            if (colonIndex > 0) {
                String key = line.substring(0, colonIndex).trim();
                String value = line.substring(colonIndex + 1).trim();
                
                switch (key) {
                    case "ProductID":
                        productID = value;
                        break;
                    case "ProductType":
                        productType = value;
                        break;
                    case "ProductName":
                        productName = value;
                        break;
                    case "Description":
                        description = value;
                        break;
                    case "BasePrice":
                        try {
                            basePrice = Double.parseDouble(value);
                        } catch (NumberFormatException e) {
                            basePrice = 0.0;
                        }
                        break;
                    case "CollectionID":
                        collectionID = value.isEmpty() ? null : value;
                        break;
                    default:
                        // Check if it's a list field (comma-separated or single value)
                        // Common list fields: Colors, Sizes, MaterialIDs, TopNotes, MiddleNotes, BaseNotes
                        if (key.equals("Colors") || key.equals("Sizes") || key.equals("MaterialIDs") || 
                            key.equals("TopNotes") || key.equals("MiddleNotes") || key.equals("BaseNotes")) {
                            List<String> list = new java.util.ArrayList<>();
                            if (!value.isEmpty()) {
                                if (value.contains(",")) {
                                    // Multiple values separated by commas
                                    for (String item : value.split(",")) {
                                        String trimmed = item.trim();
                                        if (!trimmed.isEmpty()) {
                                            list.add(trimmed);
                                        }
                                    }
                                } else {
                                    // Single value
                                    list.add(value.trim());
                                }
                            }
                            listFields.put(key, list);
                        } else {
                            fields.put(key, value);
                        }
                        break;
                }
            }
        }
        
        if (productID == null || productType == null || productName == null) {
            return null;
        }
        
        Product product = null;
        switch (productType) {
            case "Garment":
                product = new Garment(
                    productID, productName, description, basePrice, collectionID,
                    fields.getOrDefault("GarmentType", ""),
                    fields.getOrDefault("FabricType", ""),
                    fields.getOrDefault("Embellishments", "")
                );
                if (listFields.containsKey("Colors")) {
                    for (String color : listFields.get("Colors")) {
                        ((Garment) product).addColor(color);
                    }
                }
                if (listFields.containsKey("Sizes")) {
                    for (String size : listFields.get("Sizes")) {
                        ((Garment) product).addSize(size);
                    }
                }
                if (listFields.containsKey("MaterialIDs")) {
                    for (String material : listFields.get("MaterialIDs")) {
                        product.addMaterial(material);
                    }
                }
                break;
                
            case "Accessory":
                product = new Accessory(
                    productID, productName, description, basePrice, collectionID,
                    fields.getOrDefault("AccessoryType", ""),
                    fields.getOrDefault("PrimaryMaterial", ""),
                    fields.getOrDefault("HardwareFinish", ""),
                    fields.getOrDefault("Dimensions", "")
                );
                if (listFields.containsKey("MaterialIDs")) {
                    for (String material : listFields.get("MaterialIDs")) {
                        product.addMaterial(material);
                    }
                }
                break;
                
            case "Footwear":
                product = new Footwear(
                    productID, productName, description, basePrice, collectionID,
                    fields.getOrDefault("ShoeType", ""),
                    fields.getOrDefault("materialType", ""),
                    fields.getOrDefault("HeelHeight", ""),
                    fields.getOrDefault("SoleType", "")
                );
                if (listFields.containsKey("Sizes")) {
                    for (String size : listFields.get("Sizes")) {
                        ((Footwear) product).addSize(size);
                    }
                }
                if (listFields.containsKey("MaterialIDs")) {
                    for (String material : listFields.get("MaterialIDs")) {
                        product.addMaterial(material);
                    }
                }
                break;
                
            case "Fragrance":
                product = new Fragrance(
                    productID, productName, description, basePrice, collectionID,
                    fields.getOrDefault("ScentFamily", ""),
                    fields.getOrDefault("Concentration", ""),
                    fields.getOrDefault("BottleDesign", "")
                );
                if (listFields.containsKey("TopNotes")) {
                    for (String note : listFields.get("TopNotes")) {
                        ((Fragrance) product).addTopNote(note);
                    }
                }
                if (listFields.containsKey("MiddleNotes")) {
                    for (String note : listFields.get("MiddleNotes")) {
                        ((Fragrance) product).addMiddleNote(note);
                    }
                }
                if (listFields.containsKey("BaseNotes")) {
                    for (String note : listFields.get("BaseNotes")) {
                        ((Fragrance) product).addBaseNote(note);
                    }
                }
                if (listFields.containsKey("MaterialIDs")) {
                    for (String material : listFields.get("MaterialIDs")) {
                        product.addMaterial(material);
                    }
                }
                break;
                
            default:
                System.err.println("Unknown product type: " + productType);
                return null;
        }
        
        return product;
    } catch (Exception e) {
        System.err.println("Error parsing product from file: " + e.getMessage());
        e.printStackTrace();
        return null;
    }
}

public void loadAllProducts() {
    List<String> files = fileStorage.listFiles("products");
    int loadedCount = 0;
    
    for (String filename : files) {
        if (filename.endsWith(".txt")) {
            String productID = filename.substring(0, filename.length() - 4);
            if (loadProduct(productID) != null) {
                loadedCount++;
            }
        }
    }
    
    updateProductCounter();
    
    if (loadedCount > 0) {
        System.out.println("Loaded " + loadedCount + " product(s) from files.");
    }
}

@Override
public boolean updateProduct(String productID, Map<String, Object> details) {
    Product product = productCache.get(productID);
    
    if (product == null) {
        System.err.println("Product not found in cache: " + productID);
        return false;
    }
    
    if (details.containsKey("productName")) {
        product.setProductName((String) details.get("productName"));
    }
    if (details.containsKey("description")) {
        product.setDescription((String) details.get("description"));
    }
    if (details.containsKey("basePrice")) {
        product.setBasePrice((Double) details.get("basePrice"));
    }
    
   
    if (product instanceof Garment) {
        updateGarment((Garment) product, details);
    } else if (product instanceof Accessory) {
        updateAccessory((Accessory) product, details);
    } else if (product instanceof Footwear) {
        updateFootwear((Footwear) product, details);
    } else if (product instanceof Fragrance) {
        updateFragrance((Fragrance) product, details);
    }
    
    
    if (!product.validate()) {
        System.err.println("Product validation failed after update");
        return false;
    }
    
    return saveProduct(productID);
}

private void updateGarment(Garment garment, Map<String, Object> details) {
    if (details.containsKey("garmentType")) {
        garment.setGarmentType((String) details.get("garmentType"));
    }
    if (details.containsKey("fabricType")) {
        garment.setFabricType((String) details.get("fabricType"));
    }
    if (details.containsKey("embellishments")) {
        garment.setEmbellishments((String) details.get("embellishments"));
    }
}

private void updateAccessory(Accessory accessory, Map<String, Object> details) {
    if (details.containsKey("accessoryType")) {
        accessory.setAccessoryType((String) details.get("accessoryType"));
    }
    if (details.containsKey("primaryMaterial")) {
        accessory.setPrimaryMaterial((String) details.get("primaryMaterial"));
    }
    if (details.containsKey("hardwareFinish")) {
        accessory.setHardwareFinish((String) details.get("hardwareFinish"));
    }
    if (details.containsKey("dimensions")) {
        accessory.setDimensions((String) details.get("dimensions"));
    }
}

private void updateFootwear(Footwear footwear, Map<String, Object> details) {
    if (details.containsKey("shoeType")) {
        footwear.setShoeType((String) details.get("shoeType"));
    }
    if (details.containsKey("leatherType")) {
        footwear.setShoeType((String) details.get("leatherType"));
    }
    if (details.containsKey("heelHeight")) {
        footwear.setHeelHeight((String) details.get("heelHeight"));
    }
    if (details.containsKey("soleType")) {
        footwear.setSoleType((String) details.get("soleType"));
    }
}

private void updateFragrance(Fragrance fragrance, Map<String, Object> details) {
    if (details.containsKey("scentFamily")) {
        fragrance.setScentFamily((String) details.get("scentFamily"));
    }
    if (details.containsKey("concentration")) {
        fragrance.setConcentration((String) details.get("concentration"));
    }
    if (details.containsKey("bottleDesign")) {
        fragrance.setBottleDesign((String) details.get("bottleDesign"));
    }
}
}
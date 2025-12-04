import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;

import interfaces.ICollectionManager;
import interfaces.IProductManager;
import products.Product;
import interfaces.IFileStorage;

public class CollectionManager implements ICollectionManager {
    private IFileStorage fileStorage;
    private IProductManager productManager;
    private Map<String, Collection> collectionCache;
    private int collectionCounter;

    public CollectionManager(IFileStorage fileStorage, IProductManager productManager) {
        this.fileStorage = fileStorage;
        this.productManager = productManager;
        this.collectionCache = new HashMap<>();
        this.collectionCounter = 1;
        loadAllCollections();
    }

    public String generateCollectionID() {
        String newID = String.format("C%03d", collectionCounter++);
        // Ensure we don't generate an ID that already exists
        while (collectionCache.containsKey(newID) || fileStorage.fileExists("collections/" + newID + ".txt")) {
            newID = String.format("C%03d", collectionCounter++);
        }
        return newID;
    }
    
    private void updateCollectionCounter() {
        int maxCounter = 0;
        for (String id : collectionCache.keySet()) {
            if (id.startsWith("C") && id.length() == 4) {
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
        List<String> files = fileStorage.listFiles("collections");
        for (String filename : files) {
            if (filename.endsWith(".txt")) {
                String id = filename.substring(0, filename.length() - 4);
                if (id.startsWith("C") && id.length() == 4) {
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
        collectionCounter = maxCounter + 1;
    }

    @Override
    public boolean validateCollectionData(String collectionName, String season, 
                                         String designTheme, String priceTier) {
        return collectionName != null && !collectionName.isEmpty() &&
               season != null && !season.isEmpty() &&
               designTheme != null && !designTheme.isEmpty() &&
               priceTier != null && !priceTier.isEmpty();
    }

    public boolean checkDuplicateCollection(String collectionID) {
        String filename = "collections/" + collectionID + ".txt";
        return fileStorage.fileExists(filename);
    }

    @Override
    public String createCollection(String collectionName, String season, 
                                  String designTheme, String priceTier, 
                                  String designerID) {
        if (!validateCollectionData(collectionName, season, designTheme, priceTier)) {
            System.err.println("Collection validation failed");
            return null;
        }

        String collectionID = generateCollectionID();

        Collection collection = new Collection(
            collectionID, collectionName, season, 
            designTheme, priceTier, designerID
        );

        collectionCache.put(collectionID, collection);
        System.out.println("Collection created: " + collectionID);
        return collectionID;
    }

    @Override
    public boolean addProductToCollection(String collectionID, String productID) {
        Collection collection = collectionCache.get(collectionID);
        if (collection == null) {
            System.err.println("Collection not found: " + collectionID);
            return false;
        }

        collection.addProduct(productID);
        return true;
    }

    @Override
    public boolean removeProductFromCollection(String collectionID, String productID) {
        Collection collection = collectionCache.get(collectionID);
        if (collection == null) {
            System.err.println("Collection not found: " + collectionID);
            return false;
        }

        if (!collection.getProductIDs().contains(productID)) {
            System.err.println("Product not found in collection: " + productID);
            return false;
        }

        collection.removeProduct(productID);
        return true;
    }

    @Override
    public boolean saveCollection(String collectionID) {
        Collection collection = collectionCache.get(collectionID);
        if (collection == null) {
            System.err.println("Collection not found: " + collectionID);
            return false;
        }

        if (!collection.validate()) {
            System.err.println("Collection validation failed for: " + collectionID);
            return false;
        }

        String filename = "collections/" + collectionID + ".txt";
        boolean success = fileStorage.writeToFile(filename, collection.toFileString());

        if (success) {
            int productCount = collection.getProductIDs().size();
            if (productCount > 0) {
                System.out.println("Saving " + productCount + " product(s) in collection...");
                int savedCount = 0;
                for (String productID : collection.getProductIDs()) {
                    if (productManager.saveProduct(productID)) {
                        System.out.println("  ✓ Product file saved: products/" + productID + ".txt");
                        savedCount++;
                    } else {
                        System.err.println("  ✗ Warning: Failed to save product " + productID);
                    }
                }
                System.out.println("Successfully saved " + savedCount + " of " + productCount + " product(s).");
            } else {
                System.out.println("No products in collection to save.");
            }
        }

        return success;
    }

    @Override
    public Object getCollection(String collectionID) {
        return collectionCache.get(collectionID);
    }

    @Override
public List<String> getAllCollectionIDs() {
    return new ArrayList<>(collectionCache.keySet());
}

@Override
public boolean removeCollection(String collectionID) {
    Collection collection = collectionCache.get(collectionID);
    
    if (collection == null) {
        System.err.println("Collection not found: " + collectionID);
        return false;
    }
    
    System.out.println("\nRemoving collection: " + collectionID);

    int deletedProducts = 0;
    for (String productID : collection.getProductIDs()) {
        String productFilename = "products/" + productID + ".txt";
        if (fileStorage.deleteFile(productFilename)) {
            System.out.println("  ✓ Deleted product file: " + productFilename);
            deletedProducts++;
        } else {
            System.err.println("  ✗ Warning: Failed to delete product file: " + productFilename);
        }
    }
    
    if (collection.getProductIDs().size() > 0) {
        System.out.println("Deleted " + deletedProducts + " of " + collection.getProductIDs().size() + " product(s).");
    }
    
    String collectionFilename = "collections/" + collectionID + ".txt";
    boolean collectionDeleted = fileStorage.deleteFile(collectionFilename);
    
    if (collectionDeleted) {
        collectionCache.remove(collectionID);
        System.out.println("✓ Collection removed successfully: " + collectionID + "\n");
        return true;
    } else {
        System.err.println("✗ Failed to delete collection file: " + collectionFilename + "\n");
        return false;
    }
}

    public boolean loadCollection(String collectionID) {
        String filename = "collections/" + collectionID + ".txt";
        String content = fileStorage.readFromFile(filename);
        
        if (content == null || content.isEmpty()) {
            return false;
        }
        
        try {
            String[] lines = content.split("\n");
            String collectionName = null;
            String season = null;
            String designTheme = null;
            String priceTier = null;
            String status = "Draft";
            LocalDate creationDate = LocalDate.now();
            String designerID = null;
            List<String> productIDs = new ArrayList<>();
            
            for (String line : lines) {
                line = line.trim();
                if (line.startsWith("CollectionID:")) {
                    // Already have the ID
                } else if (line.startsWith("CollectionName:")) {
                    collectionName = line.substring("CollectionName:".length()).trim();
                } else if (line.startsWith("Season:")) {
                    season = line.substring("Season:".length()).trim();
                } else if (line.startsWith("DesignTheme:")) {
                    designTheme = line.substring("DesignTheme:".length()).trim();
                } else if (line.startsWith("PriceTier:")) {
                    priceTier = line.substring("PriceTier:".length()).trim();
                } else if (line.startsWith("Status:")) {
                    status = line.substring("Status:".length()).trim();
                } else if (line.startsWith("CreationDate:")) {
                    String dateStr = line.substring("CreationDate:".length()).trim();
                    try {
                        creationDate = LocalDate.parse(dateStr);
                    } catch (Exception e) {
                        creationDate = LocalDate.now();
                    }
                } else if (line.startsWith("DesignerID:")) {
                    designerID = line.substring("DesignerID:".length()).trim();
                } else if (line.startsWith("ProductIDs:")) {
                    String productIDsStr = line.substring("ProductIDs:".length()).trim();
                    if (!productIDsStr.isEmpty()) {
                        String[] ids = productIDsStr.split(",");
                        for (String id : ids) {
                            id = id.trim();
                            if (!id.isEmpty()) {
                                productIDs.add(id);
                            }
                        }
                    }
                }
            }
            
            if (collectionName != null && season != null && designTheme != null && 
                priceTier != null && designerID != null) {
                Collection collection = new Collection(
                    collectionID, collectionName, season, designTheme, priceTier, designerID
                );
                collection.setStatus(status);
                collection.setCreationDate(creationDate);
                
                for (String productID : productIDs) {
                    collection.addProduct(productID);
                    // Ensure product is loaded (but don't fail if product file is missing)
                    Product product = productManager.loadProduct(productID);
                    if (product == null) {
                        System.err.println("Warning: Product " + productID + " referenced in collection " + collectionID + " but file not found.");
                    }
                }
                
                collectionCache.put(collectionID, collection);
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error loading collection " + collectionID + ": " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    public void loadAllCollections() {
        List<String> files = fileStorage.listFiles("collections");
        int loadedCount = 0;
        
        for (String filename : files) {
            if (filename.endsWith(".txt")) {
                String collectionID = filename.substring(0, filename.length() - 4);
                if (loadCollection(collectionID)) {
                    loadedCount++;
                }
            }
        }
        
        updateCollectionCounter();
        
        if (loadedCount > 0) {
            System.out.println("Loaded " + loadedCount + " collection(s) from files.");
        }
    }

}
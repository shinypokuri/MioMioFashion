import java.util.HashMap;
import java.util.Map;

import interfaces.ICollectionManager;
import interfaces.IProductManager;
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
    }

    public String generateCollectionID() {
        return String.format("C%03d", collectionCounter++);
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
            // Also save all products in the collection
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
}
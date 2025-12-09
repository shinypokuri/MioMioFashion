import java.util.Scanner;

import interfaces.ICollectionManager;
import interfaces.IProductManager;
import interfaces.IFileStorage;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class DesignManager {
    private ICollectionManager collectionManager;
    private IProductManager productManager;
    private Designer designer;
    private Scanner scanner;

    public DesignManager(IFileStorage fileStorage, Designer designer) {
        this.productManager = new ProductManager(fileStorage);
        this.collectionManager = new CollectionManager(fileStorage, productManager);
        this.designer = designer;
        this.scanner = new Scanner(System.in);
    }


    private void updateProductFlow() {
        System.out.println("\n--- Update Product Information ---");
        
        List<String> collectionIDs = collectionManager.getAllCollectionIDs();
        if (collectionIDs.isEmpty()) {
            System.out.println("No collections found.");
            return;
        }
        
        System.out.println("\nAvailable Collections:");
        for (String collID : collectionIDs) {
            Object collectionObj = collectionManager.getCollection(collID);
            if (collectionObj instanceof Collection) {
                Collection collection = (Collection) collectionObj;
                System.out.println("  " + collID + " - " + collection.getCollectionName());
            }
        }
        
        System.out.print("\nEnter Collection ID: ");
        String collectionID = scanner.nextLine();
        
        Object collectionObj = collectionManager.getCollection(collectionID);
        if (collectionObj == null || !(collectionObj instanceof Collection)) {
            System.out.println("Collection not found.");
            return;
        }
        
        Collection collection = (Collection) collectionObj;
        if (collection.getProductIDs().isEmpty()) {
            System.out.println("No products in this collection.");
            return;
        }
    
        System.out.println("\nProducts in " + collection.getCollectionName() + ":");
        for (String productID : collection.getProductIDs()) {
            products.Product product = productManager.getProduct(productID);
            if (product != null) {
                System.out.println("  " + productID + " - " + product.getProductName() + 
                                 " (" + product.getCategory() + ")");
            }
        }
        
        System.out.print("\nEnter Product ID to update: ");
        String productID = scanner.nextLine();
        
        products.Product product = productManager.getProduct(productID);
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        

        System.out.println("\n--- Current Product Information ---");
        System.out.println("Product ID: " + product.getProductID());
        System.out.println("Name: " + product.getProductName());
        System.out.println("Category: " + product.getCategory());
        System.out.println("Description: " + product.getDescription());
        System.out.println("Base Price: $" + product.getBasePrice());
        
       
        Map<String, Object> updates = new HashMap<>();
        
        System.out.print("\nEnter new product name (or press Enter to keep current): ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            updates.put("productName", newName);
        }
        
        System.out.print("Enter new description (or press Enter to keep current): ");
        String newDesc = scanner.nextLine();
        if (!newDesc.isEmpty()) {
            updates.put("description", newDesc);
        }
        
        System.out.print("Enter new base price (or press Enter to keep current): ");
        String priceInput = scanner.nextLine();
        if (!priceInput.isEmpty()) {
            try {
                double newPrice = Double.parseDouble(priceInput);
                updates.put("basePrice", newPrice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format. Keeping current price.");
            }
        }
        
        if (product.getCategory().equals("Garment")) {
            System.out.print("Enter new garment type (or press Enter to keep current): ");
            String garmentType = scanner.nextLine();
            if (!garmentType.isEmpty()) {
                updates.put("garmentType", garmentType);
            }
            
            System.out.print("Enter new fabric type (or press Enter to keep current): ");
            String fabricType = scanner.nextLine();
            if (!fabricType.isEmpty()) {
                updates.put("fabricType", fabricType);
            }
        } else if (product.getCategory().equals("Accessory")) {
            System.out.print("Enter new accessory type (or press Enter to keep current): ");
            String accessoryType = scanner.nextLine();
            if (!accessoryType.isEmpty()) {
                updates.put("accessoryType", accessoryType);
            }
            
            System.out.print("Enter new primary material (or press Enter to keep current): ");
            String primaryMaterial = scanner.nextLine();
            if (!primaryMaterial.isEmpty()) {
                updates.put("primaryMaterial", primaryMaterial);
            }
        } else if (product.getCategory().equals("Footwear")) {
            System.out.print("Enter new shoe type (or press Enter to keep current): ");
            String shoeType = scanner.nextLine();
            if (!shoeType.isEmpty()) {
                updates.put("shoeType", shoeType);
            }
            
            System.out.print("Enter new leather type (or press Enter to keep current): ");
            String leatherType = scanner.nextLine();
            if (!leatherType.isEmpty()) {
                updates.put("leatherType", leatherType);
            }
        } else if (product.getCategory().equals("Fragrance")) {
            System.out.print("Enter new scent family (or press Enter to keep current): ");
            String scentFamily = scanner.nextLine();
            if (!scentFamily.isEmpty()) {
                updates.put("scentFamily", scentFamily);
            }
            
            System.out.print("Enter new concentration (or press Enter to keep current): ");
            String concentration = scanner.nextLine();
            if (!concentration.isEmpty()) {
                updates.put("concentration", concentration);
            }
        }
        
        if (updates.isEmpty()) {
            System.out.println("\nNo changes made.");
            return;
        }
        
        System.out.print("\nConfirm update? (y/n): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            if (productManager.updateProduct(productID, updates)) {
                System.out.println("\n✓ Product updated successfully!");
            } else {
                System.out.println("\n✗ Failed to update product.");
            }
        } else {
            System.out.println("\nUpdate cancelled.");
        }
    }
    
    private void removeCollectionFlow() {
        System.out.println("\n--- Remove Product Collection ---");
        List<String> collectionIDs = collectionManager.getAllCollectionIDs();
        if (collectionIDs.isEmpty()) {
            System.out.println("No collections found.");
            return;
        }
        
        System.out.println("\nAvailable Collections:");
        for (String collID : collectionIDs) {
            Object collectionObj = collectionManager.getCollection(collID);
            if (collectionObj instanceof Collection) {
                Collection collection = (Collection) collectionObj;
                System.out.println("  " + collID + " - " + collection.getCollectionName() + 
                                 " (" + collection.getProductIDs().size() + " products)");
            }
        }
        
        System.out.print("\nEnter Collection ID to remove (or 'cancel' to cancel): ");
        String collectionID = scanner.nextLine().trim();
        
        if (collectionID.isEmpty() || collectionID.equalsIgnoreCase("cancel")) {
            System.out.println("Removal cancelled.");
            return;
        }
        
        Object collectionObj = collectionManager.getCollection(collectionID);
        if (collectionObj == null || !(collectionObj instanceof Collection)) {
            System.out.println("Collection not found.");
            return;
        }
        
        Collection collection = (Collection) collectionObj;

        System.out.println("\n--- Collection to be Removed ---");
        System.out.println("Collection ID: " + collection.getCollectionID());
        System.out.println("Name: " + collection.getCollectionName());
        System.out.println("Season: " + collection.getSeason());
        System.out.println("Status: " + collection.getStatus());
        System.out.println("Products: " + collection.getProductIDs().size());
        
        System.out.print("\nAre you sure you want to remove this collection? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            if (collectionManager.removeCollection(collectionID)) {
                System.out.println("Collection removed successfully!");
            } else {
                System.out.println("Error removing collection.");
            }
        } else {
            System.out.println("Removal cancelled.");
        }
    }

    private void removeProductFromCollectionFlow() {
        System.out.println("\n--- Remove Product from Collection ---");
        
        List<String> collectionIDs = collectionManager.getAllCollectionIDs();
        if (collectionIDs.isEmpty()) {
            System.out.println("No collections available");
            return;
        }
        
        System.out.println("\nAvailable Collections:");
        for (String collID : collectionIDs) {
            Object collectionObj = collectionManager.getCollection(collID);
            if (collectionObj instanceof Collection) {
                Collection collection = (Collection) collectionObj;
                System.out.println("  " + collID + " - " + collection.getCollectionName());
            }
        }
        
        System.out.print("\nEnter Collection ID (or 'cancel' to cancel): ");
        String collectionID = scanner.nextLine().trim();
        
        if (collectionID.isEmpty() || collectionID.equalsIgnoreCase("cancel")) {
            System.out.println("Removal cancelled. Returning to main menu.");
            return;
        }
        
        Object collectionObj = collectionManager.getCollection(collectionID);
        if (collectionObj == null || !(collectionObj instanceof Collection)) {
            System.out.println("Collection not found.");
            return;
        }
        
        Collection collection = (Collection) collectionObj;
    
        if (collection.getProductIDs().isEmpty()) {
            System.out.println("Collection has no products");
            return;
        }
        
        System.out.println("\nProducts in " + collection.getCollectionName() + ":");
        for (String productID : collection.getProductIDs()) {
            products.Product product = productManager.getProduct(productID);
            if (product != null) {
                System.out.println("  " + productID + " - " + product.getProductName() + 
                                 " (" + product.getCategory() + ")");
            } else {
                System.out.println("  " + productID + " - [Product not loaded]");
            }
        }
        
        System.out.print("\nEnter Product ID to remove (or 'cancel' to cancel): ");
        String productID = scanner.nextLine().trim();
        
        if (productID.isEmpty() || productID.equalsIgnoreCase("cancel")) {
            System.out.println("Removal cancelled. Returning to main menu.");
            return;
        }

        if (!collection.getProductIDs().contains(productID)) {
            System.out.println("Product not found in this collection.");
            return;
        }
        
        products.Product product = productManager.getProduct(productID);
        String productName = (product != null) ? product.getProductName() : productID;
        System.out.print("\nAre you sure you want to remove product " + productID + 
                        " (" + productName + ") from collection " + collectionID + "? (y/n): ");
        String confirm = scanner.nextLine();
        

        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            if (collectionManager.removeProductFromCollection(collectionID, productID)) {
                if (collectionManager.saveCollection(collectionID)) {
                    System.out.println("Product successfully removed from collection.");
                } else {
                    System.out.println("Product removed from collection, but failed to save collection.");
                }
            } else {
                System.out.println("Failed to remove product from collection.");
            }
        } else {
            System.out.println("Removal cancelled. Returning to main menu.");
        }
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- Design Department Menu ---");
            System.out.println("1. Create Collection");
            System.out.println("2. Create Product");
            System.out.println("3. Add Product to Collection");
            System.out.println("4. Save Collection");
            System.out.println("5. View Collection Details");
            System.out.println("6. Update Product Information");  // NEW
            System.out.println("7. Remove Product Collection");   // NEW
            System.out.println("8. Remove Product from Collection");  // NEW
            System.out.println("9. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
    
            switch (choice) {
                case 1:
                    createCollectionFlow();
                    break;
                case 2:
                    createProductFlow();
                    break;
                case 3:
                    addProductToCollectionFlow();
                    break;
                case 4:
                    saveCollectionFlow();
                    break;
                case 5:
                    viewCollectionFlow();
                    break;
                case 6:
                    updateProductFlow();  // NEW
                    break;
                case 7:
                    removeCollectionFlow();  // NEW
                    break;
                case 8:
                    removeProductFromCollectionFlow();  // NEW
                    break;
                case 9:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 9);
    }

    private void createCollectionFlow() {
        System.out.print("Enter Collection Name: ");
        String collectionName = scanner.nextLine();
        System.out.print("Enter Season (Spring/Summer/Fall/Winter): ");
        String season = scanner.nextLine();
        System.out.print("Enter Design Theme: ");
        String designTheme = scanner.nextLine();
        System.out.print("Enter Price Tier (Budget/Mid-Range/Luxury): ");
        String priceTier = scanner.nextLine();
        

        System.out.print("Enter Status (Draft/Ready for Review): ");
        String status = scanner.nextLine();
        
  
        if (!status.equalsIgnoreCase("Draft") && !status.equalsIgnoreCase("Ready for Review")) {
            System.out.println("Invalid status. Setting to 'Draft' by default.");
            status = "Draft";
        }

        String collectionID = collectionManager.createCollection(
            collectionName, season, designTheme, priceTier, designer.getDesignerID()
        );
        if (collectionID != null) {
            Object collectionObj = collectionManager.getCollection(collectionID);
            if (collectionObj != null && collectionObj instanceof Collection) {
                Collection collection = (Collection) collectionObj;
                collection.setStatus(status);
            }
            
            System.out.println("Collection created successfully! ID: " + collectionID);
            System.out.println("Status set to: " + status);
            designer.addCollection(collectionID);
        } else {
            System.out.println("Failed to create collection. Please check your input.");
        }
    }

    private void createProductFlow() {
        System.out.print("Enter Product Type (Garment/Accessory/Footwear/Fragrance): ");
        String productType = scanner.nextLine();
        System.out.print("Enter Collection ID (or leave empty if not assigned): ");
        String collectionIDForProduct = scanner.nextLine();
        if (collectionIDForProduct.isEmpty()) {
            collectionIDForProduct = null;
        }
        System.out.print("Enter Product Name: ");
        String productName = scanner.nextLine();
        System.out.print("Enter Description: ");
        String description = scanner.nextLine();
        System.out.print("Enter Base Price: ");
        double basePrice = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        Map<String, Object> details = new HashMap<>();
        details.put("productName", productName);
        details.put("description", description);
        details.put("basePrice", basePrice);

 
        if (productType.equalsIgnoreCase("Garment")) {
            System.out.print("Enter Garment Type: ");
            details.put("garmentType", scanner.nextLine());
            System.out.print("Enter Fabric Type: ");
            details.put("fabricType", scanner.nextLine());
            System.out.print("Enter Embellishments: ");
            details.put("embellishments", scanner.nextLine());
            System.out.print("Enter Colors (comma-separated): ");
            String colorsInput = scanner.nextLine();
            if (!colorsInput.isEmpty()) {
                List<String> colors = new ArrayList<>();
                for (String color : colorsInput.split(",")) {
                    colors.add(color.trim());
                }
                details.put("colors", colors);
            }
            System.out.print("Enter Sizes (comma-separated): ");
            String sizesInput = scanner.nextLine();
            if (!sizesInput.isEmpty()) {
                List<String> sizes = new ArrayList<>();
                for (String size : sizesInput.split(",")) {
                    sizes.add(size.trim());
                }
                details.put("sizes", sizes);
            }
        } else if (productType.equalsIgnoreCase("Accessory")) {
            System.out.print("Enter Accessory Type: ");
            details.put("accessoryType", scanner.nextLine());
            System.out.print("Enter Primary Material: ");
            details.put("primaryMaterial", scanner.nextLine());
            System.out.print("Enter Hardware Finish: ");
            details.put("hardwareFinish", scanner.nextLine());
            System.out.print("Enter Dimensions: ");
            details.put("dimensions", scanner.nextLine());
        } else if (productType.equalsIgnoreCase("Footwear")) {
            System.out.print("Enter Shoe Type: ");
            details.put("shoeType", scanner.nextLine());
            System.out.print("Enter Leather Type: ");
            details.put("leatherType", scanner.nextLine());
            System.out.print("Enter Heel Height: ");
            details.put("heelHeight", scanner.nextLine());
            System.out.print("Enter Sole Type: ");
            details.put("soleType", scanner.nextLine());
            System.out.print("Enter Sizes (comma-separated): ");
            String sizesInput = scanner.nextLine();
            if (!sizesInput.isEmpty()) {
                List<String> sizes = new ArrayList<>();
                for (String size : sizesInput.split(",")) {
                    sizes.add(size.trim());
                }
                details.put("sizes", sizes);
            }
        } else if (productType.equalsIgnoreCase("Fragrance")) {
            System.out.print("Enter Scent Family: ");
            details.put("scentFamily", scanner.nextLine());
            System.out.print("Enter Concentration: ");
            details.put("concentration", scanner.nextLine());
            System.out.print("Enter Bottle Design: ");
            details.put("bottleDesign", scanner.nextLine());
            System.out.print("Enter Top Notes (comma-separated): ");
            String topNotesInput = scanner.nextLine();
            if (!topNotesInput.isEmpty()) {
                List<String> topNotes = new ArrayList<>();
                for (String note : topNotesInput.split(",")) {
                    topNotes.add(note.trim());
                }
                details.put("topNotes", topNotes);
            }
            System.out.print("Enter Middle Notes (comma-separated): ");
            String middleNotesInput = scanner.nextLine();
            if (!middleNotesInput.isEmpty()) {
                List<String> middleNotes = new ArrayList<>();
                for (String note : middleNotesInput.split(",")) {
                    middleNotes.add(note.trim());
                }
                details.put("middleNotes", middleNotes);
            }
            System.out.print("Enter Base Notes (comma-separated): ");
            String baseNotesInput = scanner.nextLine();
            if (!baseNotesInput.isEmpty()) {
                List<String> baseNotes = new ArrayList<>();
                for (String note : baseNotesInput.split(",")) {
                    baseNotes.add(note.trim());
                }
                details.put("baseNotes", baseNotes);
            }
        }

        String productID = productManager.createProduct(
            productType, collectionIDForProduct, details
        );
        if (productID != null) {
            System.out.println("Product created successfully! ID: " + productID);
            
            // Save the product file immediately
            if (productManager.saveProduct(productID)) {
                System.out.println("✓ Product file saved: products/" + productID + ".txt");
            } else {
                System.out.println("⚠ Warning: Product created but file could not be saved.");
            }
            
            if (collectionIDForProduct != null) {
                if (collectionManager.addProductToCollection(collectionIDForProduct, productID)) {
                    System.out.println("✓ Product " + productID + " added to collection " + collectionIDForProduct);
                } else {
                    System.out.println("⚠ Warning: Product created but could not be added to collection.");
                }
            } else {
                System.out.println("Note: Product not assigned to a collection. Use option 3 to add it later.");
            }
        } else {
            System.out.println("Failed to create product. Please check your input.");
        }
    }

    private void addProductToCollectionFlow() {
        System.out.print("Enter Collection ID: ");
        String collID = scanner.nextLine();
        System.out.print("Enter Product ID: ");
        String prodID = scanner.nextLine();

        if (collectionManager.addProductToCollection(collID, prodID)) {
            System.out.println("Product " + prodID + " added to collection " + collID);
        } else {
            System.out.println("Failed to add product to collection.");
        }
    }

    private void saveCollectionFlow() {
        System.out.print("Enter Collection ID to save: ");
        String saveCollID = scanner.nextLine();

        Object collectionObj = collectionManager.getCollection(saveCollID);
        if (collectionObj != null && collectionObj instanceof Collection) {
            Collection collection = (Collection) collectionObj;
            System.out.println("\nCollection contains " + collection.getProductIDs().size() + " product(s): " + collection.getProductIDs());
        }

        if (collectionManager.saveCollection(saveCollID)) {
            System.out.println("\n✓ Collection " + saveCollID + " saved successfully!");
        } else {
            System.out.println("✗ Failed to save collection.");
        }
    }

    private void viewCollectionFlow() {
        System.out.print("Enter Collection ID to view: ");
        String viewCollID = scanner.nextLine();

        Object collectionObj = collectionManager.getCollection(viewCollID);
        if (collectionObj != null && collectionObj instanceof Collection) {
            Collection collection = (Collection) collectionObj;
            System.out.println("\n--- Collection Details ---");
            System.out.println("Collection ID: " + collection.getCollectionID());
            System.out.println("Name: " + collection.getCollectionName());
            System.out.println("Season: " + collection.getSeason());
            System.out.println("Design Theme: " + collection.getDesignTheme());
            System.out.println("Price Tier: " + collection.getPriceTier());
            System.out.println("Status: " + collection.getStatus());
            System.out.println("Creation Date: " + collection.getCreationDate());
            System.out.println("Designer ID: " + collection.getDesignerID());
            System.out.println("Products: " + collection.getProductIDs());
        } else {
            System.out.println("Collection not found.");
        }
    }
}
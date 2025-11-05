package design.interfaces;

public interface ICollectionManager {
    String createCollection(String collectionName, String season, 
                          String designTheme, String priceTier, String designerID);
    boolean saveCollection(String collectionID);
    Object getCollection(String collectionID);
    boolean validateCollectionData(String collectionName, String season, 
                                  String designTheme, String priceTier);
    boolean addProductToCollection(String collectionID, String productID);
}
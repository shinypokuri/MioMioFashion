package interfaces;

import java.util.Collections;


public interface ICollectionManager {
    String createCollection(String collectionName, String season, 
                          String designTheme, String priceTier, String designerID);
    boolean saveCollection(String collectionID);
    Collections getCollection(String collectionID);
    boolean validateCollectionData(String collectionName, String season, 
                                  String designTheme, String priceTier);
    boolean addProductToCollection(String collectionID, String productID);
}
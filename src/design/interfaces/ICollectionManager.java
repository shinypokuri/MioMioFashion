package interfaces;

import java.util.List;

public interface ICollectionManager {
    boolean validateCollectionData(String collectionName, String season, 
                                   String designTheme, String priceTier);
    String createCollection(String collectionName, String season, 
                           String designTheme, String priceTier, String designerID);
    boolean addProductToCollection(String collectionID, String productID);
    boolean removeProductFromCollection(String collectionID, String productID);
    boolean saveCollection(String collectionID);
    Object getCollection(String collectionID);
    
  
    boolean removeCollection(String collectionID);
    List<String> getAllCollectionIDs();
}
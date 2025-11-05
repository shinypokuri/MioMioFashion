package interfaces;

import java.util.Map;

import products.Product;

public interface IProductManager {
    String createProduct(String type, String collectionID, Map<String, Object> details);
    boolean saveProduct(String productID);
    Product getProduct(String productID);
}
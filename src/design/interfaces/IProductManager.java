package design.interfaces;
import design.products.Product;
import java.util.Map;

public interface IProductManager {
    String createProduct(String type, String collectionID, Map<String, Object> details);
    boolean saveProduct(String productID);
    Product getProduct(String productID);
}
package Service;

import Model.Product;
import Persistence.ProductRepository;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

/**
 *
 * @author kevin
 */
public class ProductService {
    
    private final ImageService imageService = new ImageService();
    
    ProductRepository productrepository = new ProductRepository();
    
    /**
     * List the data returned in the getProducts method of ProductRepository.
     * 
     * @return Returns an object that stores the data returned from the getProducts method of ProductRepository.
     */
    public List<Product> listProductsTable(){
        return productrepository.getProducts();
    }
    
    public List<Product> getProductsByCategoryId(String categoryID) {
        return productrepository.getProductsByCategoryId(categoryID);
    }
    
    /**
     * Validates whether the product has been registered with all fields filled in correctly so that they can be saved.
     * 
     * @param p the saved product.
     * @return  A message describing the result.
     */
    public String validateProduct(Product p){
        if(p.getProductBarcode().trim().isEmpty() || p.getProductName().trim().isEmpty()){
            return "The GTIN and the product name are required";
        }
        
        if(p.getProductPriceSale()<= 0){
            return "The product's price must be greater than 0";
        }
        
        if(p.getProductCategoryID().trim().isEmpty()){
            return "You must select a category";
        }
        
        if(p.getProductStock()< 0 || p.getProductStockAlert()< 0 ){
            return "Stock levels cannot be negative";
        }
        
        return null;
    }

    public String saveProduct(Product p, File image) {
        String error = validateProduct(p);

        if (error != null) {
            return error;
        }

        try {
            if (image != null) {
                p.setProductImageDirection(imageService.saveProductImage(image, p.getProductBarcode()));
            }
        } catch (IOException e) {
            return "The image could not be saved";
        }

        if (productrepository.insertProduct(p)) {
            return "Product successfully saved";
        }

        return "The product could not be saved";
    }
    
    /**
     * Check the validity of a product's new data and update it if all the rules are met.
     * 
     * @param p the product with the new information.
     * @return A message describing the result.
     */
    public String updateProduct(Product p){
        String error = validateProduct(p);
        
        if (error != null) {
            return error;
        }
        
        if(productrepository.updateProduct(p)){
            return "Product successfully updated";
        }
        
        return "The product could not be updated";
    }
    
    /**
    * Deletes the product with the given GTIN.
     * 
    * @param gtin the GTIN of the product to delete.
    * @return A message describing the result.
    */
    public String deleteProduct(String productID){
        if(productID == null || productID.trim().isEmpty()){
            return "The ID is required to delete a product";
        }
    
        if(productrepository.deleteProduct(productID)){
            return "Product successfully deleted";
        }
    
        return "The product could not be deleted";
    }
    
    public String assignProductsToCategory(Set<String> productIDs, String categoryID) {

        if (productIDs == null || productIDs.isEmpty()) {
            return "You must select at least one product";
        }

        if (productrepository.assignProductsToCategory(productIDs, categoryID)) {
            return "Products successfully assigned to category";
        }

        return "The products could not be assigned to category";
    }

    /**
     * Gets the total number of units in stock across all products.
     *
     * @return the sum of the stock of all products
     */
    public int getTotalStock() {
        return productrepository.getTotalStock();
    }

    /**
     * Gets the number of products whose stock has reached or fallen below the minimum.
     *
     * @return the number of products with low stock
     */
    public int getLowStockCount() {
        return productrepository.getLowStockCount();
    }

    /**
     * Gets the number of registered categories.
     *
     * @return the total number of categories
     */
    public int getCategoriesCount() {
        return productrepository.getCategoriesCount();
    }
}

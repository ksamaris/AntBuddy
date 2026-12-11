package Persistence;

import Model.Product;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Set;

/**
 *
 * @author kevin
 */
public class ProductRepository {
    
    /**
     * It searches for products stored in the database using an SQL statement and stores them in productslist.
     * 
     * @return returns the productslist list.
     */
    public List<Product> getProducts() {
        
        ConnectionDB objcon = new ConnectionDB();
        
        String sql = "SELECT p.product_id, p.category_id, p.product_barcode, p.product_name, "
           + "p.product_stock, p.product_stock_alert, p.unit_measure_id, "
           + "u.unit_measure_name, p.product_description, p.product_image_path, "
           + "p.product_price_cost, p.product_price_sale "
           + "FROM app.product p "
           + "JOIN app.unit_measure u ON u.unit_measure_id = p.unit_measure_id";
        
        List<Product> productslist = new ArrayList<>();

        try (Connection conn = objcon.establishConnection();                
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                
                Product product = new Product();
                
                product.setProductID(rs.getString("product_id"));
                product.setProductCategoryID(rs.getString("category_id"));
                product.setProductBarcode(rs.getString("product_barcode"));
                product.setProductName(rs.getString("product_name"));
                product.setProductStock(rs.getInt("product_stock"));
                product.setProductStockAlert(rs.getInt("product_stock_alert"));
                product.setProductUnitMeasureID(rs.getLong("unit_measure_id"));
                product.setProductUnitMeasureName(rs.getString("unit_measure_name"));
                product.setProductDescription(rs.getString("product_description"));
                product.setProductImageDirection(rs.getString("product_image_path"));
                product.setProductPriceCost(rs.getDouble("product_price_cost"));
                product.setProductPriceSale(rs.getDouble("product_price_sale"));
                
                productslist.add(product);
            }

        } catch (SQLException e) {
            System.err.println("ERROR : " + e.toString());
        }

        return productslist;
    }
    
    public List<Product> getProductsByCategoryId(String categoryID){
        List<Product> productsList = new ArrayList<>();
        
        if(categoryID == null || categoryID.isBlank()){
            return productsList;
        }
        
        String sql = "SELECT * FROM reportes.v_product_details "
                + "WHERE category_id = ?";
        
        ConnectionDB connector = new ConnectionDB();
        
        try (Connection conn = connector.establishConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setLong(1, Long.parseLong(categoryID));
            
            try(ResultSet rs = ps.executeQuery()){
                
                while(rs.next()){
                    
                    Product product = new Product();
                    
                    product.setProductID(rs.getString("product_id"));
                    product.setProductCategoryID(rs.getString("category_id"));
                    product.setProductBarcode(rs.getString("product_barcode"));
                    product.setProductName(rs.getString("product_name"));
                    product.setProductStock(rs.getInt("product_stock"));
                    product.setProductStockAlert(rs.getInt("product_stock_alert"));
                    product.setProductUnitMeasureID(rs.getLong("unit_measure_id"));
                    product.setProductUnitMeasureName(rs.getString("unit_measure_name"));
                    product.setProductDescription(rs.getString("product_description"));
                    product.setProductImageDirection(rs.getString("product_image_path"));
                    product.setProductPriceCost(rs.getDouble("product_price_cost"));
                    product.setProductPriceSale(rs.getDouble("product_price_sale"));
                    
                    productsList.add(product);
                }
            }
        } catch (SQLException | NumberFormatException e) {
            System.err.println("ERROR retrieving category products: " + e.getMessage());
        }
        return productsList;
    }
    
    /**
     * Establish a connection to the database to insert the new product data.
     * 
     * @return Returns a Boolean value to confirm whether or not the process was successful.
     */
    public boolean insertProduct(Product p){
        boolean saved = false; 
        
        
        try{
            ConnectionDB objcon = new ConnectionDB();
            Connection conn = objcon.establishConnection();
            
            String sql = "INSERT INTO app.product "
                + "(category_id, product_barcode, product_name, "
                + "product_stock, product_stock_alert, unit_measure_id, product_description, "
                + "product_image_path, product_price_cost, product_price_sale) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, Long.parseLong(p.getProductCategoryID()));
            ps.setString(2, p.getProductBarcode());
            ps.setString(3, p.getProductName());
            ps.setInt(4, p.getProductStock());
            ps.setInt(5, p.getProductStockAlert());
            ps.setLong(6, p.getProductUnitMeasureID());
            ps.setString(7, p.getProductDescription());
            ps.setString(8, p.getProductImageDirection());
            ps.setDouble(9, p.getProductPriceCost());
            ps.setDouble(10, p.getProductPriceSale());
            
            if (ps.executeUpdate() > 0) {
            saved = true;
            
            ps.close();
            conn.close();
            }
            
        }catch(Exception e){
            System.err.println("ERROR: " + e);
            return false;
        }
        
        return saved;
    }
    
    public boolean updateProduct(Product p){
        boolean updated = false; 
        
        try{
            ConnectionDB objcon = new ConnectionDB();
            Connection conn = objcon.establishConnection();
            
            String sql = "UPDATE app.product SET "
                + "category_id = ?, "
                + "product_barcode = ?, "
                + "product_name = ?, "
                + "product_stock = ?, "
                + "product_stock_alert = ?, "
                + "unit_measure_id = ?, "
                + "product_description = ?, "
                + "product_image_path = ?, "
                + "product_price_cost = ?, "
                + "product_price_sale = ? "
                + "WHERE product_id = ?";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, Long.parseLong(p.getProductCategoryID()));
            ps.setString(2, p.getProductBarcode());
            ps.setString(3, p.getProductName());
            ps.setInt(4, p.getProductStock());
            ps.setInt(5, p.getProductStockAlert());
            ps.setLong(6, p.getProductUnitMeasureID());
            ps.setString(7, p.getProductDescription());
            ps.setString(8, p.getProductImageDirection());
            ps.setDouble(9, p.getProductPriceCost());
            ps.setDouble(10, p.getProductPriceSale());
            ps.setLong(11, Long.parseLong(p.getProductID()));
            
            if (ps.executeUpdate() > 0) {
            updated = true;
            }
            
            ps.close();
            conn.close();
            
        }catch(SQLException e){
            System.err.println("Error: "+ e.toString());
            return false;
        }
        
        return updated;
    }
    
    /**
    * Deletes a product from the database, identified by its GTIN.
     * 
    * @param gtin the GTIN of the product to delete.
    * @return true if the product was deleted, false otherwise.
    */
    public boolean deleteProduct(String productID){
        boolean deleted = false;
    
        try{
            ConnectionDB objcon = new ConnectionDB();
            Connection conn = objcon.establishConnection();
        
            String sql = "DELETE FROM app.product WHERE product_id = ?";
        
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, Long.parseLong(productID));
        
            if (ps.executeUpdate() > 0) {
                deleted = true;
            }
        
            ps.close();
            conn.close();
        
        }catch(SQLException e){
            System.err.println("ERROR : " + e.toString());
        }
    
        return deleted;
    }
    
    /**
     * Receives an SQL statement to retrieve a numeric result from the database.
     * 
     * @param sql the SQL query to execute; it must return a single numeric value
     * @return numerical result of the query, or 0 if no rows are found or an error occurs.
     */
    private int getNumber(String sql) {
        int result = 0;
        
        ConnectionDB objcon = new ConnectionDB();
        
        try (Connection conn = objcon.establishConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
                
            ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                result = rs.getInt(1);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    /**
    * Calculates the total number of units in stock across all products.
    *
    * @return the sum of the stock column, or 0 if there are no products
    */
    public int getTotalStock() {
        return getNumber("SELECT COALESCE(SUM(product_stock), 0) FROM app.product");
    }

    /**
    * Counts the products whose stock has reached or fallen below the minimum.
    *
    * @return the number of products with low stock
    */
    public int getLowStockCount() {
        return getNumber("SELECT COUNT(*) FROM app.product "
                + "WHERE product_stock <= product_stock_alert");
    }

    /**
    * Counts the categories registered in the database.
    *
    * @return the total number of categories
    */
    public int getCategoriesCount() {
        return getNumber("SELECT COUNT(*) FROM app.category");
    }

    public boolean assignProductsToCategory(Set<String> productIDs, String categoryID) {

        if (productIDs == null || productIDs.isEmpty()
                || categoryID == null || categoryID.isBlank()) {
            return false;
        }

        String sql = "UPDATE app.product SET category_id = ? WHERE product_id = ?";

        try (Connection conn = new ConnectionDB().establishConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            try {
                long categoryId = Long.parseLong(categoryID);

                for (String productID : productIDs) {
                    ps.setLong(1, categoryId);
                    ps.setLong(2, Long.parseLong(productID));
                    ps.addBatch();
                }

                int[] results = ps.executeBatch();

                for (int result : results) {
                    if (result == Statement.EXECUTE_FAILED) {
                        conn.rollback();
                        return false;
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException | NumberFormatException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException | NumberFormatException e) {
            System.err.println("ERROR assigning products to category: " + e.getMessage());
            return false;
        }
    }    
}

package UI;

import Model.Product;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

/**
 *
 * @author kevin
 */
public class ProductCardController {

    private static final double ALERT_MARGIN = 1.25;
    private static final String COLOR_OK = "#4DC44D";
    private static final String COLOR_ALERT = "#F5C518";
    private static final String COLOR_CRITICAL = "#E53935";
    
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private AnchorPane apProductsCardsBase;

    @FXML
    private ImageView imgProduct;

    @FXML
    private Label lblCategoryProduct;

    @FXML
    private Label lblNameProduct;

    @FXML
    private Label lblPriceProduct;

    @FXML
    private ProgressBar pbProductStockQuantity;
    
    private Product product;
    private ImagePicker imagePicker;

    @FXML
    void onProductCardClicked(MouseEvent event) {
        InventoryController.selectedProduct = product;
        InventoryController.showProductDetails("/fxml/ProductDetails.fxml");
    }

    @FXML
    void initialize() {
        assert apProductsCardsBase != null : "fx:id=\"apProductsCardsBase\" was not injected: check your FXML file 'ProductCard.fxml'.";
        assert imgProduct != null : "fx:id=\"imgProduct\" was not injected: check your FXML file 'ProductCard.fxml'.";
        assert lblCategoryProduct != null : "fx:id=\"lblCategoryProduct\" was not injected: check your FXML file 'ProductCard.fxml'.";
        assert lblNameProduct != null : "fx:id=\"lblNameProduct\" was not injected: check your FXML file 'ProductCard.fxml'.";
        assert lblPriceProduct != null : "fx:id=\"lblPriceProduct\" was not injected: check your FXML file 'ProductCard.fxml'.";
        assert pbProductStockQuantity != null : "fx:id=\"pbProductStockQuantity\" was not injected: check your FXML file 'ProductCard.fxml'.";
    }
    
    public void setProduct(Product product) {
        this.product = product;
        
        if(product.getProductImageDirection() == null || product.getProductImageDirection() == ""){
            imagePicker = new ImagePicker(imgProduct, "system/Product.jpeg");
        }else{
            imagePicker = new ImagePicker(imgProduct, product.getProductImageDirection());
        }
        
        lblNameProduct.setText(product.getProductName());
        lblCategoryProduct.setText(product.getProductCategoryID());
        lblPriceProduct.setText(String.format("$ %,.2f", product.getProductPriceSale()));
        showStock(product);
    }
    
    private void showStock(Product product) {
        double reference = Math.max(product.getProductStockAlert()* 2.0, 1);
        double progress = Math.min(product.getProductStock()/ reference, 1.0);
        pbProductStockQuantity.setProgress(progress);
        pbProductStockQuantity.setStyle("-fx-accent: " + stockColor(product) + ";");
    }
    
    private String stockColor(Product product) {
        if (product.getProductStock()<= product.getProductStockAlert()) {
            return COLOR_CRITICAL;
        }
        if (product.getProductStock()<= product.getProductStockAlert()* ALERT_MARGIN) {
            return COLOR_ALERT;
        }
        return COLOR_OK;
    }
}


package UI;

import Model.Category;
import Model.Product;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 *
 * @author kevin
 */
public class ProductDetailsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView imgDetailsProduct;

    @FXML
    private Label lblDetailsProductCategory;

    @FXML
    private Label lblDetailsProductCost;

    @FXML
    private Label lblDetailsProductDescription;

    @FXML
    private Label lblDetailsProductID;

    @FXML
    private Label lblDetailsProductName;

    @FXML
    private Label lblDetailsProductPrice;

    @FXML
    private Label lblDetailsProductStock;

    @FXML
    private Label lblDetailsProductStockAlertLow;

    @FXML
    private Label lblDetailsProductUnitMeasure;

    @FXML
    private Label lblDetailsSKU;

    @FXML
    private Label lblTitleProductCategory;

    @FXML
    private Label lblTitleProductCost;

    @FXML
    private Label lblTitleProductDescription;

    @FXML
    private Label lblTitleProductID;

    @FXML
    private Label lblTitleProductPrice;

    @FXML
    private Label lblTitleProductSKU;

    @FXML
    private Label lblTitleProductSotckAlertLow;

    @FXML
    private Label lblTitleProductStock;

    @FXML
    private Label lblTitleProductUnitMeasure;

    @FXML
    private Pane pnDetail1;
    
    private ImagePicker imagePicker;
    
    @FXML
    void initialize() {
        assert imgDetailsProduct != null : "fx:id=\"imgDetailsProduct\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductCategory != null : "fx:id=\"lblDetailsProductCategory\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductCost != null : "fx:id=\"lblDetailsProductCost\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductDescription != null : "fx:id=\"lblDetailsProductDescription\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductID != null : "fx:id=\"lblDetailsProductID\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductName != null : "fx:id=\"lblDetailsProductName\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductPrice != null : "fx:id=\"lblDetailsProductPrice\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductStock != null : "fx:id=\"lblDetailsProductStock\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductStockAlertLow != null : "fx:id=\"lblDetailsProductStockAlertLow\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsProductUnitMeasure != null : "fx:id=\"lblDetailsProductUnitMeasure\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblDetailsSKU != null : "fx:id=\"lblDetailsSKU\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductCategory != null : "fx:id=\"lblTitleProductCategory\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductCost != null : "fx:id=\"lblTitleProductCost\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductDescription != null : "fx:id=\"lblTitleProductDescription\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductID != null : "fx:id=\"lblTitleProductID\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductPrice != null : "fx:id=\"lblTitleProductPrice\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductSKU != null : "fx:id=\"lblTitleProductSKU\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductSotckAlertLow != null : "fx:id=\"lblTitleProductSotckAlertLow\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductStock != null : "fx:id=\"lblTitleProductStock\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert lblTitleProductUnitMeasure != null : "fx:id=\"lblTitleProductUnitMeasure\" was not injected: check your FXML file 'ProductDetails.fxml'.";
        assert pnDetail1 != null : "fx:id=\"pnDetail1\" was not injected: check your FXML file 'ProductDetails.fxml'.";

    }

    public void loadProductDetails(Product product, Category category){
        if(product.getProductImageDirection() == null || product.getProductImageDirection() == ""){
            imagePicker = new ImagePicker(imgDetailsProduct, "system/Product.jpeg");
        }else{
            imagePicker = new ImagePicker(imgDetailsProduct, product.getProductImageDirection());
        }
        lblDetailsProductName.setText(product.getProductName());
        lblDetailsProductID.setText(product.getProductID());
        lblDetailsSKU.setText(product.getProductBarcode());
        lblDetailsProductCategory.setText(category.getCategoryName());
        lblDetailsProductCost.setText(String.format("$ %,.2f", product.getProductPriceCost()));
        lblDetailsProductPrice.setText(String.format("$ %,.2f", product.getProductPriceSale()));
        lblDetailsProductStock.setText(String.valueOf(product.getProductStock()));
        lblDetailsProductStockAlertLow.setText(String.valueOf(product.getProductStockAlert()));
        lblDetailsProductUnitMeasure.setText(product.getProductUnitMeasureName());
        lblDetailsProductDescription.setText(product.getProductDescription());
        
    }
}


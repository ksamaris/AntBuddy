package UI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 *
 * @author kevin
 */
public class AddProductsCategoryController {

    @FXML
    private AnchorPane apAddProductsCategory;

    @FXML
    private Button btnAddProductCategory;

    @FXML
    private Button btnReturnToCategory;

    @FXML
    private TableColumn<?, ?> colProductBarcode;

    @FXML
    private TableColumn<?, ?> colProductCost;

    @FXML
    private TableColumn<?, ?> colProductID;

    @FXML
    private TableColumn<?, ?> colProductID1;

    @FXML
    private TableColumn<?, ?> colProductName;

    @FXML
    private TableColumn<?, ?> colProductSale;

    @FXML
    private TableColumn<?, ?> colProductStock;

    @FXML
    private TableColumn<?, ?> colSeletedtProduct;

    @FXML
    private ImageView imgDeleteCategory;

    @FXML
    private Pane pnAddProductsCategoryFormBase;

    @FXML
    private TableView<?> tblInventoryProducts;

    @FXML
    private TextField txtSearchInventoryProducts;

    @FXML
    void handleAddProductCategory(ActionEvent event) {

    }

    @FXML
    void handleDeleteCategory(MouseEvent event) {

    }

    @FXML
    void handleGoBack(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert apAddProductsCategory != null : "fx:id=\"apAddProductsCategory\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert btnAddProductCategory != null : "fx:id=\"btnAddProductCategory\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert btnReturnToCategory != null : "fx:id=\"btnReturnToCategory\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colProductBarcode != null : "fx:id=\"colProductBarcode\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colProductCost != null : "fx:id=\"colProductCost\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colProductID != null : "fx:id=\"colProductID\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colProductID1 != null : "fx:id=\"colProductID1\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colProductName != null : "fx:id=\"colProductName\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colProductSale != null : "fx:id=\"colProductSale\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colProductStock != null : "fx:id=\"colProductStock\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert colSeletedtProduct != null : "fx:id=\"colSeletedtProduct\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert imgDeleteCategory != null : "fx:id=\"imgDeleteCategory\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert pnAddProductsCategoryFormBase != null : "fx:id=\"pnAddProductsCategoryFormBase\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert tblInventoryProducts != null : "fx:id=\"tblInventoryProducts\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";
        assert txtSearchInventoryProducts != null : "fx:id=\"txtSearchInventoryProducts\" was not injected: check your FXML file 'AddProductsCategory.fxml'.";

    }

}

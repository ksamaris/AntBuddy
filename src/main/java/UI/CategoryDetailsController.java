package UI;

import Model.Category;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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
public class CategoryDetailsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private AnchorPane apCategoryDetails;

    @FXML
    private Button btnCategoryAddProduct;

    @FXML
    private Button btnCategoryDeleteProduct;

    @FXML
    private Button btnGoBack;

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
    private ImageView imgDeleteCategory;

    @FXML
    private ImageView imgDetailsCategory;

    @FXML
    private Label lblCategoryID;

    @FXML
    private Label lblCategoryDescription;

    @FXML
    private Label lblCategoryStock;

    @FXML
    private Label lblNameCategory;

    @FXML
    private Label lblTitleCategoryDescription;

    @FXML
    private Label lblTitleCategoryID;

    @FXML
    private Label lblTitleCategoryStock;

    @FXML
    private Pane pnCategoryDetailsFormBase;

    @FXML
    private Pane pnDetailsCategoryBase;

    @FXML
    private TableView<?> tblCategoryProducts;

    @FXML
    private TextField txtSearchProducts;
    
    private ImagePicker imagePicker;

    @FXML
    void handleCategoryAddProduct(ActionEvent event) {

    }

    @FXML
    void handleCategoryDeleteProduct(ActionEvent event) {

    }

    @FXML
    void handleDeleteCategory(MouseEvent event) {

    }

    @FXML
    void handleGoBack(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert apCategoryDetails != null : "fx:id=\"apCategoryDetails\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert btnCategoryAddProduct != null : "fx:id=\"btnCategoryAddProduct\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert btnCategoryDeleteProduct != null : "fx:id=\"btnCategoryDeleteProduct\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert btnGoBack != null : "fx:id=\"btnGoBack\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert colProductBarcode != null : "fx:id=\"colProductBarcode\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert colProductCost != null : "fx:id=\"colProductCost\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert colProductID != null : "fx:id=\"colProductID\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert colProductID1 != null : "fx:id=\"colProductID1\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert colProductName != null : "fx:id=\"colProductName\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert colProductSale != null : "fx:id=\"colProductSale\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert colProductStock != null : "fx:id=\"colProductStock\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert imgDeleteCategory != null : "fx:id=\"imgDeleteCategory\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert imgDetailsCategory != null : "fx:id=\"imgDetailsCategory\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert lblCategoryID != null : "fx:id=\"lblCategoryID\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert lblCategoryStock != null : "fx:id=\"lblCategoryStock\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert lblNameCategory != null : "fx:id=\"lblNameCategory\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert lblTitleCategoryDescription != null : "fx:id=\"lblTitleCategoryDescription\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert lblTitleCategoryID != null : "fx:id=\"lblTitleCategoryID\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert lblTitleCategoryStock != null : "fx:id=\"lblTitleCategoryStock\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert pnCategoryDetailsFormBase != null : "fx:id=\"pnCategoryDetailsFormBase\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert pnDetailsCategoryBase != null : "fx:id=\"pnDetailsCategoryBase\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert tblCategoryProducts != null : "fx:id=\"tblCategoryProducts\" was not injected: check your FXML file 'CategoryDetails.fxml'.";
        assert txtSearchProducts != null : "fx:id=\"txtSearchProducts\" was not injected: check your FXML file 'CategoryDetails.fxml'.";

        loadCategoryDetails();
    }

    /**
     * Loads the selected category information into the view.
     */
    private void loadCategoryDetails() {

        Category category = CategoriesController.selectedCategoryCard;

        if (category == null) {
            System.err.println("ERROR: No category was selected.");
            return;
        }

        if(category.getCategoryImageDirection() == null || category.getCategoryImageDirection() == ""){
            imagePicker = new ImagePicker(imgDetailsCategory, "system/CategoryDefault.png");
        }else{
            imagePicker = new ImagePicker(imgDetailsCategory, category.getCategoryDescription());
        }
        lblNameCategory.setText(category.getCategoryName());

        lblCategoryID.setText(category.getCategoryID());

        lblCategoryStock.setText(
                String.valueOf(category.getCategoryStock())
        );

        lblCategoryDescription.setText(
                category.getCategoryDescription() != null
                ? category.getCategoryDescription()
                : "No description available."
        );
    }

}

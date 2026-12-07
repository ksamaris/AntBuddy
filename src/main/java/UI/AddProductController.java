package UI;

import Model.Category;
import Model.Product;
import Model.UnitMeasure;
import Service.CategoryService;
import Service.ProductService;
import Service.UnitMeasureService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 *
 * @author kevin
 */
public class AddProductController {

    @FXML
    private AnchorPane apAddProductBase;

    @FXML
    private Button btnAddProductCancel;

    @FXML
    private Button btnAddProductChooseImage;

    @FXML
    private Button btnAddProductSave;

    @FXML
    private ComboBox<Category> cmbProductCategory;

    @FXML
    private ComboBox<UnitMeasure> cmbProductUnitMeasure;

    @FXML
    private ImageView imgProductImage;

    @FXML
    private Label lblAddProduct;

    @FXML
    private Label lblProductBarcode;

    @FXML
    private Label lblProductCategory;

    @FXML
    private Label lblProductDescription;

    @FXML
    private Label lblProductImage;

    @FXML
    private Label lblProductName;

    @FXML
    private Label lblProductPriceCost;

    @FXML
    private Label lblProductPriceSale;

    @FXML
    private Label lblProductStock;

    @FXML
    private Label lblProductStockAlert;

    @FXML
    private Pane pnAddProductForm;

    @FXML
    private Pane pnProductDescriptionBase;

    @FXML
    private Pane pnProductImageBase;

    @FXML
    private TextArea taProductDescription;

    @FXML
    private TextField txtProductBarcode;

    @FXML
    private TextField txtProductName;

    @FXML
    private TextField txtProductPriceCost;

    @FXML
    private TextField txtProductPriceSale;

    @FXML
    private TextField txtProductStock;

    @FXML
    private TextField txtProductStockAlert;

    @FXML
    private TextField txtProductID;

    private final ProductService productService = new ProductService();
    private CategoryService categoryService = new CategoryService();
    private UnitMeasureService unitMeasureService = new UnitMeasureService();
    private ImagePicker imagePicker;

    @FXML
    void handleChooseImage(ActionEvent event) {
        imagePicker.chooseImage(btnAddProductChooseImage.getScene().getWindow());
    }

    @FXML
    void handleSave(ActionEvent event) {
        try {
            Product product = new Product();

            if (cmbProductCategory.getValue() == null) {
                product.setProductCategoryID("");
            } else {
                product.setProductCategoryID(cmbProductCategory.getValue().getCategoryID());
            }

            if (cmbProductUnitMeasure.getValue() == null) {
                new Alert(Alert.AlertType.WARNING, "You must select a unit of measure").show();
                return;
            }
            product.setProductUnitMeasureID(cmbProductUnitMeasure.getValue().getUnitMeasureID());

            product.setProductBarcode(txtProductBarcode.getText().trim());
            product.setProductName(txtProductName.getText().trim());
            product.setProductStock(Integer.parseInt(txtProductStock.getText().trim()));
            product.setProductStockAlert(Integer.parseInt(txtProductStockAlert.getText().trim()));
            product.setProductDescription(taProductDescription.getText().trim());
            product.setProductPriceCost(Double.parseDouble(txtProductPriceCost.getText().trim()));
            product.setProductPriceSale(Double.parseDouble(txtProductPriceSale.getText().trim()));

            String message = productService.saveProduct(product, imagePicker.getSelected());
            new Alert(Alert.AlertType.INFORMATION, message).show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.WARNING, "Prices and stock must be numbers").show();
        }

    }

    @FXML
    void handleAddCancel(ActionEvent event) {
        BaseMenuController.navigateTo("/fxml/Inventory.fxml");
    }

    @FXML
    void initialize() {
        assert apAddProductBase != null : "fx:id=\"apAddProductBase\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert btnAddProductCancel != null : "fx:id=\"btnAddProductCancel\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert btnAddProductChooseImage != null : "fx:id=\"btnAddProductChooseImage\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert btnAddProductSave != null : "fx:id=\"btnAddProductSave\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert cmbProductCategory != null : "fx:id=\"cmbProductCategory\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert imgProductImage != null : "fx:id=\"imgProductImage\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblAddProduct != null : "fx:id=\"lblAddProduct\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductBarcode != null : "fx:id=\"lblProductBarcode\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductCategory != null : "fx:id=\"lblProductCategory\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductDescription != null : "fx:id=\"lblProductDescription\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductImage != null : "fx:id=\"lblProductImage\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductName != null : "fx:id=\"lblProductName\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductPriceCost != null : "fx:id=\"lblProductPriceCost\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductPriceSale != null : "fx:id=\"lblProductPriceSale\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductStock != null : "fx:id=\"lblProductStock\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert lblProductStockAlert != null : "fx:id=\"lblProductStockAlert\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert pnAddProductForm != null : "fx:id=\"pnAddProductForm\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert pnProductDescriptionBase != null : "fx:id=\"pnProductDescriptionBase\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert pnProductImageBase != null : "fx:id=\"pnProductImageBase\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert taProductDescription != null : "fx:id=\"taProductDescription\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert txtProductBarcode != null : "fx:id=\"txtProductBarcode\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert txtProductName != null : "fx:id=\"txtProductName\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert txtProductPriceCost != null : "fx:id=\"txtProductPriceCost\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert txtProductPriceSale != null : "fx:id=\"txtProductPriceSale\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert txtProductStock != null : "fx:id=\"txtProductStock\" was not injected: check your FXML file 'AddProduct.fxml'.";
        assert txtProductStockAlert != null : "fx:id=\"txtProductStockAlert\" was not injected: check your FXML file 'AddProduct.fxml'.";

        imagePicker = new ImagePicker(imgProductImage, "system/AddImage.jpeg");
        loadCategories();
        loadUnitMeasures();
    }

    private void loadCategories() {
        for (Category category : categoryService.listProductsTable()) {
            cmbProductCategory.getItems().add(category);
        }
    }

    private void loadUnitMeasures() {
        for (UnitMeasure unitMeasure : unitMeasureService.uistUnitMeasures()) {
            cmbProductUnitMeasure.getItems().add(unitMeasure);
        }
    }
}

package UI;

import Model.Category;
import Model.Product;
import Model.UnitMeasure;
import Service.CategoryService;
import Service.ProductService;
import Service.UnitMeasureService;
import java.net.URL;
import java.util.ResourceBundle;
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
public class ModifyProductController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private AnchorPane apModifyProductBase;

    @FXML
    private Button btnModifyProductCancel;

    @FXML
    private Button btnModifyProductChangeImage;

    @FXML
    private Button btnModifyProductSave;

    @FXML
    private ComboBox<Category> cmbModifyProductCategory;

    @FXML
    private ComboBox<UnitMeasure> cmbModifyProductUnitMeasure;

    @FXML
    private ImageView imgModifyProductImage;

    @FXML
    private Label lblModifyProduct;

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
    private Label lblProductUnitMeasure;

    @FXML
    private Pane pnModifyProductDescriptionBase;

    @FXML
    private Pane pnModifyProductForm;

    @FXML
    private Pane pnModifyProductImageBase;

    @FXML
    private TextArea taModifyProductDescription;

    @FXML
    private TextField txtModifyProductBarcode;

    @FXML
    private TextField txtModifyProductName;

    @FXML
    private TextField txtModifyProductPriceCost;

    @FXML
    private TextField txtModifyProductPriceSale;

    @FXML
    private TextField txtModifyProductStock;

    @FXML
    private TextField txtModifyProductStockAlert;

    private final ProductService productService = new ProductService();
    private CategoryService categoryService = new CategoryService();
    private UnitMeasureService unitMeasureService = new UnitMeasureService();
    private ImagePicker imagePicker;
    private String productID;
    private String productImagePath;

    @FXML
    void handleChooseImage(ActionEvent event) {

    }

    @FXML
    void handleSave(ActionEvent event) {
        try {
            Product product = new Product();
            product.setProductID(productID);
            product.setProductImageDirection(productImagePath);

            if (cmbModifyProductCategory.getValue() == null) {
                product.setProductCategoryID("");
            } else {
                product.setProductCategoryID(cmbModifyProductCategory.getValue().getCategoryID());
            }

            if (cmbModifyProductUnitMeasure.getValue() == null) {
                new Alert(Alert.AlertType.WARNING, "You must select a unit of measure").show();
                return;
            }
            product.setProductUnitMeasureID(cmbModifyProductUnitMeasure.getValue().getUnitMeasureID());

            product.setProductBarcode(txtModifyProductBarcode.getText().trim());
            product.setProductName(txtModifyProductName.getText().trim());
            product.setProductStock(Integer.parseInt(txtModifyProductStock.getText().trim()));
            product.setProductStockAlert(Integer.parseInt(txtModifyProductStockAlert.getText().trim()));
            product.setProductDescription(taModifyProductDescription.getText().trim());
            product.setProductPriceCost(Double.parseDouble(txtModifyProductPriceCost.getText().trim()));
            product.setProductPriceSale(Double.parseDouble(txtModifyProductPriceSale.getText().trim()));

            String message = productService.updateProduct(product);
            new Alert(Alert.AlertType.INFORMATION, message).show();
            if (message.equals("Product successfully updated")) {
                InventoryController.selectedProduct = null;
                BaseMenuController.navigateTo("/fxml/Inventory.fxml");
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Prices and stock must be numbers").show();
        }
    }

    @FXML
    void handleModifyCancel(ActionEvent event) {
        BaseMenuController.navigateTo("/fxml/Inventory.fxml");
    }

    @FXML
    void initialize() {
        assert apModifyProductBase != null : "fx:id=\"apModifyProductBase\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert btnModifyProductCancel != null : "fx:id=\"btnModifyProductCancel\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert btnModifyProductChangeImage != null : "fx:id=\"btnModifyProductChangeImage\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert btnModifyProductSave != null : "fx:id=\"btnModifyProductSave\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert cmbModifyProductCategory != null : "fx:id=\"cmbModifyProductCategory\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert cmbModifyProductUnitMeasure != null : "fx:id=\"cmbModifyProductUnitMeasure\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert imgModifyProductImage != null : "fx:id=\"imgModifyProductImage\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblModifyProduct != null : "fx:id=\"lblModifyProduct\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductBarcode != null : "fx:id=\"lblProductBarcode\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductCategory != null : "fx:id=\"lblProductCategory\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductDescription != null : "fx:id=\"lblProductDescription\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductImage != null : "fx:id=\"lblProductImage\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductName != null : "fx:id=\"lblProductName\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductPriceCost != null : "fx:id=\"lblProductPriceCost\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductPriceSale != null : "fx:id=\"lblProductPriceSale\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductStock != null : "fx:id=\"lblProductStock\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductStockAlert != null : "fx:id=\"lblProductStockAlert\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert lblProductUnitMeasure != null : "fx:id=\"lblProductUnitMeasure\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert pnModifyProductDescriptionBase != null : "fx:id=\"pnModifyProductDescriptionBase\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert pnModifyProductForm != null : "fx:id=\"pnModifyProductForm\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert pnModifyProductImageBase != null : "fx:id=\"pnModifyProductImageBase\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert taModifyProductDescription != null : "fx:id=\"taModifyProductDescription\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert txtModifyProductBarcode != null : "fx:id=\"txtModifyProductBarcode\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert txtModifyProductName != null : "fx:id=\"txtModifyProductName\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert txtModifyProductPriceCost != null : "fx:id=\"txtModifyProductPriceCost\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert txtModifyProductPriceSale != null : "fx:id=\"txtModifyProductPriceSale\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert txtModifyProductStock != null : "fx:id=\"txtModifyProductStock\" was not injected: check your FXML file 'ModifyProduct.fxml'.";
        assert txtModifyProductStockAlert != null : "fx:id=\"txtModifyProductStockAlert\" was not injected: check your FXML file 'ModifyProduct.fxml'.";

        loadCategories();
        loadUnitMeasures();
        if (InventoryController.selectedProduct != null) {
            setProduct(InventoryController.selectedProduct);
        }
    }

    private void loadCategories() {
        for (Category category : categoryService.listProductsTable()) {
            cmbModifyProductCategory.getItems().add(category);
        }
    }

    private void loadUnitMeasures() {
        for (UnitMeasure unitMeasure : unitMeasureService.uistUnitMeasures()) {
            cmbModifyProductUnitMeasure.getItems().add(unitMeasure);
        }
    }

    public void setProduct(Product p) {
        productID = p.getProductID();
        productImagePath = p.getProductImageDirection();

        if (productImagePath == null || productImagePath.isEmpty()) {
            imagePicker = new ImagePicker(imgModifyProductImage, "system/Product.jpeg");
        } else {
            imagePicker = new ImagePicker(imgModifyProductImage, productImagePath);
        }
        txtModifyProductBarcode.setText(p.getProductBarcode());
        txtModifyProductBarcode.setEditable(false);
        txtModifyProductName.setText(p.getProductName());
        txtModifyProductPriceCost.setText(String.valueOf(p.getProductPriceCost()));
        txtModifyProductPriceSale.setText(String.valueOf(p.getProductPriceSale()));
        txtModifyProductStock.setText(String.valueOf(p.getProductStock()));
        txtModifyProductStockAlert.setText(String.valueOf(p.getProductStockAlert()));
        taModifyProductDescription.setText(p.getProductDescription());

        for (Category c : cmbModifyProductCategory.getItems()) {
            if (c.getCategoryID().equals(p.getProductCategoryID())) {
                cmbModifyProductCategory.setValue(c);
            }
        }

        for (UnitMeasure u : cmbModifyProductUnitMeasure.getItems()) {
            if (u.getUnitMeasureID() == p.getProductUnitMeasureID()) {
                cmbModifyProductUnitMeasure.setValue(u);
                break;
            }
        }
    }
}

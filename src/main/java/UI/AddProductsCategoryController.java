package UI;

import Model.Category;
import Model.Product;
import Service.ImageService;
import Service.ProductService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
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
    private TableColumn<Product, String> colProductBarcode;

    @FXML
    private TableColumn<Product, Double> colProductCost;

    @FXML
    private TableColumn<Product, String> colProductID;

    @FXML
    private TableColumn<Product, String> colProductID1;

    @FXML
    private TableColumn<Product, String> colProductName;

    @FXML
    private TableColumn<Product, Double> colProductSale;

    @FXML
    private TableColumn<Product, Integer> colProductStock;

    @FXML
    private TableColumn<Product, Boolean> colSeletedtProduct;

    @FXML
    private ImageView imgDeleteCategory;

    @FXML
    private Pane pnAddProductsCategoryFormBase;

    @FXML
    private TableView<Product> tblInventoryProducts;

    @FXML
    private TextField txtSearchInventoryProducts;

    private Category category;
    private final ProductService productService = new ProductService();
    private final ImageService imageService = new ImageService();
    private FilteredList<Product> filteredProducts;
    private final Set<String> selectedProducts = new HashSet<>();
    private final Map<String, BooleanProperty> productSelection = new HashMap<>();

    @FXML
    void handleAddProductCategory(ActionEvent event) {
        if (category == null) {
            System.out.println("ERROR: No category selected.");
            return;
        }

        if (selectedProducts.isEmpty()) {
            System.out.println("WARNING: You must select at least one product.");
            return;
        }

        String result = productService.assignProductsToCategory(
                selectedProducts,
                category.getCategoryID()
        );

        System.out.println(result);

        if (result.equals("Products successfully assigned to category")) {
            System.out.println("SUCCESS: Products assigned successfully.");

            BaseMenuController.navigateTo("/fxml/CategoryDetails.fxml");
        } else {
            System.out.println("ERROR: Could not assign products to category.");
        }
    }

    @FXML
    void handleAdd(MouseEvent event) {

    }

    @FXML
    void handleGoBack(ActionEvent event) {
        BaseMenuController.navigateTo("/fxml/CategoryDetails.fxml");
    }

    @FXML
    void initialize() {
        category = CategoriesController.selectedCategoryCard;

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

        tblInventoryProducts.setEditable(true);
        colSeletedtProduct.setEditable(true);

        configureProductTable();
        loadInventoryProducts();
        searchProducts();
    }

    private void configureProductTable() {

        colProductID.setCellValueFactory(
                new PropertyValueFactory<>("productID")
        );

        colProductBarcode.setCellValueFactory(
                new PropertyValueFactory<>("productBarcode")
        );

        colProductName.setCellValueFactory(
                new PropertyValueFactory<>("productName")
        );

        colProductCost.setCellValueFactory(
                new PropertyValueFactory<>("productPriceCost")
        );

        colProductSale.setCellValueFactory(
                new PropertyValueFactory<>("productPriceSale")
        );

        colProductStock.setCellValueFactory(
                new PropertyValueFactory<>("productStock")
        );

        colProductID1.setCellValueFactory(
                new PropertyValueFactory<>("productImageDirection")
        );

        colProductID1.setCellFactory(column -> new TableCell<Product, String>() {

            private final ImageView imageView = new ImageView();

            {
                imageView.setFitWidth(50);
                imageView.setFitHeight(50);
                imageView.setPreserveRatio(true);
            }

            @Override
            protected void updateItem(String imagePath, boolean empty) {

                super.updateItem(imagePath, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    imageView.setImage(imageService.load(imagePath, 50));
                    setGraphic(imageView);
                }
            }
        });

        colSeletedtProduct.setCellValueFactory(cellData -> {

            Product product = cellData.getValue();
            String productID = product.getProductID();

            BooleanProperty selected = productSelection.computeIfAbsent(
                    productID,
                    id -> {
                        SimpleBooleanProperty property = new SimpleBooleanProperty(false);

                        property.addListener((observable, oldValue, newValue) -> {
                            if (newValue) {
                                selectedProducts.add(id);
                            } else {
                                selectedProducts.remove(id);
                            }
                        });

                        return property;
                    }
            );

            return selected;
        });

        colSeletedtProduct.setCellFactory(
                CheckBoxTableCell.forTableColumn(colSeletedtProduct)
        );
    }

    private void loadInventoryProducts() {

        List<Product> products = productService.listProductsTable();

        products.removeIf(product
                -> product.getProductCategoryID().equals(category.getCategoryID())
        );

        filteredProducts = new FilteredList<>(
                FXCollections.observableArrayList(products)
        );

        tblInventoryProducts.setItems(filteredProducts);
    }

    private void searchProducts() {

        txtSearchInventoryProducts.textProperty().addListener((observable, oldValue, newValue) -> {

            filteredProducts.setPredicate(product
                    -> product.matches(newValue.toLowerCase())
            );

        });
    }
}

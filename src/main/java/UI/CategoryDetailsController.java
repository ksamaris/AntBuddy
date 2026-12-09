package UI;

import Model.Category;
import Model.Product;
import Service.ImageService;
import Service.ProductService;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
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
    private TableView<Product> tblCategoryProducts;

    @FXML
    private TextField txtSearchProducts;

    private final ImageService imageService = new ImageService();
    private ProductService productService = new ProductService();
    private FilteredList<Product> filteredProducts;

    @FXML
    void handleCategoryAddProduct(ActionEvent event) {
        BaseMenuController.navigateTo("/fxml/AddProductsCategory.fxml");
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
        configureProductTable();
        loadCategoryProducts();
        configureProductSearch();
    }

    /**
     * Loads the selected category information into the view.
     */
    private void loadCategoryDetails() {

        Category category = CategoriesController.selectedCategoryCard;

        imgDetailsCategory.setImage(
                imageService.load(
                        category.getCategoryImageDirection(),
                        200
                )
        );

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
                    imageView.setImage(null);
                    setGraphic(null);
                } else {
                    imageView.setImage(imageService.load(imagePath, 50));
                    setGraphic(imageView);
                }
            }
        });
    }

    private void loadCategoryProducts() {

        Category category = CategoriesController.selectedCategoryCard;

        if (category == null) {
            System.err.println("ERROR: No category was selected.");
            return;
        }

        List<Product> products = productService.getProductsByCategoryId(
                category.getCategoryID()
        );

        filteredProducts = new FilteredList<>(
                FXCollections.observableArrayList(products),
                product -> true
        );

        tblCategoryProducts.setItems(filteredProducts);
    }

    private void configureProductSearch() {
        txtSearchProducts.textProperty().addListener((observable, oldValue, newValue) -> {

            filteredProducts.setPredicate(product
                    -> product.getProductName().toLowerCase().contains(newValue.toLowerCase())
                    || product.getProductBarcode().contains(newValue)
                    || product.getProductID().contains(newValue)
            );

        });
    }

}

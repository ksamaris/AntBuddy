package UI;

import Model.Category;
import Model.Product;
import Service.CategoryService;
import Service.ProductService;
import java.io.IOException;
import java.util.List;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;

/**
 * Controller of Inventory.fxml. Shows the products of the inventory and handles
 * the search, add, modify and delete actions.
 *
 * @author kevin
 */
public class InventoryController {

    @FXML
    private Button btnAddProduct;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnFilter;

    @FXML
    private Button btnModify;

    @FXML
    private FlowPane fpProducts;

    @FXML
    private Pane pnDetail;

    @FXML
    private ScrollPane scpProducts;

    @FXML
    private TextField txtSearchProducts;

    @FXML
    private Pane apContentDetailBase;

    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();
    private List<Product> allProducts = List.of();

    private static InventoryController instanceInventoryController;
    public static Product selectedProduct;
    public static Category selectedCategory;

    @FXML
    void handleAddProduct(ActionEvent event) {
        BaseMenuController.navigateTo("/fxml/AddProduct.fxml");
    }

    @FXML
    void handleDelete(ActionEvent event) {
        if (selectedProduct == null) {
            System.out.println("No product selected");
            return;
        }

        try {
            if (ConfirmationMessageConfig.show(
                    "Delete product",
                    "Are you sure you want to delete this product from your inventory? This action cannot be undone.",
                    "Delete",
                    "Cancel")) {

                String result = productService.deleteProduct(
                        selectedProduct.getProductID()
                );

                System.out.println(result);

                if (result.equals("Product successfully deleted")) {
                    selectedProduct = null;
                    loadProducts();
                    showProductDetailsOff();
                }
            }
        } catch (IOException e) {
            System.err.println("Error showing confirmation window: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    void handleFilter(ActionEvent event) {

    }

    @FXML
    void handleModify(ActionEvent event) {
        if (selectedProduct == null) {
            System.out.println("Select a product in order to modify it.");
            return;
        }
        BaseMenuController.navigateTo("/fxml/ModifyProduct.fxml");
    }

    @FXML
    void initialize() {
        instanceInventoryController = this;

        assert btnAddProduct != null : "fx:id=\"btnAddProduct\" was not injected: check your FXML file 'Inventory.fxml'.";
        assert btnDelete != null : "fx:id=\"btnDelete\" was not injected: check your FXML file 'Inventory.fxml'.";
        assert btnFilter != null : "fx:id=\"btnFilter\" was not injected: check your FXML file 'Inventory.fxml'.";
        assert btnModify != null : "fx:id=\"btnModify\" was not injected: check your FXML file 'Inventory.fxml'.";
        assert fpProducts != null : "fx:id=\"fpProducts\" was not injected: check your FXML file 'Inventory.fxml'.";
        assert pnDetail != null : "fx:id=\"pnDetail\" was not injected: check your FXML file 'Inventory.fxml'.";
        assert scpProducts != null : "fx:id=\"scpProducts\" was not injected: check your FXML file 'Inventory.fxml'.";
        assert txtSearchProducts != null : "fx:id=\"txtSearchProducts\" was not injected: check your FXML file 'Inventory.fxml'.";

        txtSearchProducts.textProperty().addListener((obs, oldText, newText) -> showProducts());
        loadProducts();
        showProductDetailsOff();
    }

    private void loadProducts() {
        Task<List<Product>> task = new Task<>() {
            @Override
            protected List<Product> call() {
                return productService.listProductsTable();
            }
        };
        task.setOnSucceeded(e -> {
            allProducts = task.getValue();
            showProducts();
        });
        task.setOnFailed(e
                -> fpProducts.getChildren().setAll(new Label("The products could not be loaded")));

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

    private void showProducts() {
        String text = txtSearchProducts.getText().trim().toLowerCase();
        fpProducts.getChildren().clear();
        for (Product product : allProducts) {
            if (product.matches(text)) {
                fpProducts.getChildren().add(createCard(product));
            }
        }
    }

    private Node createCard(Product product) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ProductCard.fxml"));
            Node card = loader.load();
            ProductCardController controller = loader.getController();
            controller.setProduct(product);
            return card;
        } catch (IOException e) {
            e.printStackTrace();
            return new Label("Error loading the card");
        }
    }

    public static void showProductDetails(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    InventoryController.class.getResource(fxmlPath)
            );

            Parent view = loader.load();

            ProductDetailsController controller = loader.getController();

            List<Category> categories = instanceInventoryController.categoryService.listProductsTable();

            Category selectedCategory = null;

            for (Category category : categories) {
                if (category.getCategoryID().equals(selectedProduct.getProductCategoryID())) {
                    selectedCategory = category;
                    break;
                }
            }

            controller.loadProductDetails(selectedProduct, selectedCategory);

            instanceInventoryController.apContentDetailBase.getChildren().setAll(view);

        } catch (IOException e) {
            e.printStackTrace();

            instanceInventoryController.apContentDetailBase.getChildren().setAll(
                    new Label("Error al cargar los detalles de los productos")
            );
        }
    }

    private void showProductDetailsOff() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/ProductDetailsOff.fxml")
            );

            Parent view = loader.load();

            ProductDetailsOffController controller = loader.getController();
            controller.setImageProductDetailsOff();

            apContentDetailBase.getChildren().setAll(view);

        } catch (IOException e) {
            e.printStackTrace();

            apContentDetailBase.getChildren().setAll(
                    new Label("Error loading the initial view")
            );
        }
    }
}

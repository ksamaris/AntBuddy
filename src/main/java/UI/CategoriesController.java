package UI;

import Model.Category;
import Service.CategoryService;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;

/**
 *
 * @author kevin
 */
public class CategoriesController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private AnchorPane apCategoriesBase;

    @FXML
    private AnchorPane apCategoriesCards;

    @FXML
    private Button btnAddCategory;

    @FXML
    private Button btnCategoryFilter;

    @FXML
    private FlowPane fpCategoriesCards;

    @FXML
    private Pane pnCategoryCardsBase;

    @FXML
    private Pane pnTopCategoryMenuBar;

    @FXML
    private ScrollPane scpCategoriesCards;

    @FXML
    private TextField txtSearchCategories;
    
    private final CategoryService categoryService = new CategoryService();
    private List<Category> allCategories = List.of();
    public static Category selectedCategoryCard;

    @FXML
    void handleAddCategory(ActionEvent event) {
        BaseMenuController.navigateTo("/fxml/AddCategory.fxml");
    }

    @FXML
    void handleFilter(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert apCategoriesBase != null : "fx:id=\"apCategoriesBase\" was not injected: check your FXML file 'Categories.fxml'.";
        assert apCategoriesCards != null : "fx:id=\"apCategoriesCards\" was not injected: check your FXML file 'Categories.fxml'.";
        assert btnAddCategory != null : "fx:id=\"btnAddCategory\" was not injected: check your FXML file 'Categories.fxml'.";
        assert btnCategoryFilter != null : "fx:id=\"btnCategoryFilter\" was not injected: check your FXML file 'Categories.fxml'.";
        assert fpCategoriesCards != null : "fx:id=\"fpCategoriesCards\" was not injected: check your FXML file 'Categories.fxml'.";
        assert pnCategoryCardsBase != null : "fx:id=\"pnCategoryCardsBase\" was not injected: check your FXML file 'Categories.fxml'.";
        assert pnTopCategoryMenuBar != null : "fx:id=\"pnTopCategoryMenuBar\" was not injected: check your FXML file 'Categories.fxml'.";
        assert scpCategoriesCards != null : "fx:id=\"scpCategoriesCards\" was not injected: check your FXML file 'Categories.fxml'.";
        assert txtSearchCategories != null : "fx:id=\"txtSearchCategories\" was not injected: check your FXML file 'Categories.fxml'.";

        txtSearchCategories.textProperty().addListener((obs, oldText, newText) -> showCategories());
        loadCategories();
    }
    
    private void loadCategories() {
        Task<List<Category>> task = new Task<>() {
            @Override
            protected List<Category> call() {
                return categoryService.listProductsTable();
            }
        };
        task.setOnSucceeded(e -> {
            allCategories = task.getValue();
            showCategories();
        });
        task.setOnFailed(e ->
                fpCategoriesCards.getChildren().setAll(new Label("The products could not be loaded")));

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

    private void showCategories() {
        String text = txtSearchCategories.getText().trim().toLowerCase();
        fpCategoriesCards.getChildren().clear();
        for (Category category : allCategories) {
            if (category.matches(text)) {
                fpCategoriesCards.getChildren().add(createCard(category));
            }
        }
    }

    private Node createCard(Category category) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/CategoryCard.fxml"));
            Node card = loader.load();
            CategoryCardController controller = loader.getController();
            controller.setCategory(category);
            return card;
        } catch (IOException e) {
            e.printStackTrace();
            return new Label("Error loading the card");
        }
    }

}

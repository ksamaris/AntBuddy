package UI;

import Model.Category;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

/**
 *
 * @author kevin
 */
public class CategoryCardController {

    @FXML
    private AnchorPane apCategoryCardBase;

    @FXML
    private ImageView imgCategory;

    @FXML
    private Label lblStockCategory;

    @FXML
    private Label lblTitleCategory;
    
    @FXML
    void initialize() {
        assert apCategoryCardBase != null : "fx:id=\"apCategoryCardBase\" was not injected: check your FXML file 'CategoryCard.fxml'.";
        assert imgCategory != null : "fx:id=\"imgCategory\" was not injected: check your FXML file 'CategoryCard.fxml'.";
        assert lblStockCategory != null : "fx:id=\"lblStockCategory\" was not injected: check your FXML file 'CategoryCard.fxml'.";
        assert lblTitleCategory != null : "fx:id=\"lblTitleCategory\" was not injected: check your FXML file 'CategoryCard.fxml'.";
    }
    
    public void setCategory(Category category) {
        lblTitleCategory.setText(category.getCategoryName());
        lblStockCategory.setText(String.valueOf(category.getCategoryStock()));
    }
}

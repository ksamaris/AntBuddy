package UI;

import Model.Category;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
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
    
    private ImagePicker imagePicker;
    private Category category;
    
    @FXML
    void onCategoryCardClicked(MouseEvent event) {
        if (category == null) {
            System.err.println("No category selected.");
            return;
        }
        CategoriesController.selectedCategoryCard = category;
        BaseMenuController.navigateTo("/fxml/CategoryDetails.fxml");
    }
    
    @FXML
    void initialize() {
        assert apCategoryCardBase != null : "fx:id=\"apCategoryCardBase\" was not injected: check your FXML file 'CategoryCard.fxml'.";
        assert imgCategory != null : "fx:id=\"imgCategory\" was not injected: check your FXML file 'CategoryCard.fxml'.";
        assert lblStockCategory != null : "fx:id=\"lblStockCategory\" was not injected: check your FXML file 'CategoryCard.fxml'.";
        assert lblTitleCategory != null : "fx:id=\"lblTitleCategory\" was not injected: check your FXML file 'CategoryCard.fxml'.";
    }
    
    public void setCategory(Category category) {
        this.category = category;
        lblTitleCategory.setText(category.getCategoryName());
        lblStockCategory.setText(String.valueOf(category.getCategoryStock()));
        
        if(category.getCategoryImageDirection() == null || category.getCategoryImageDirection() == ""){
            imagePicker = new ImagePicker(imgCategory, "system/CategoryDefault.png");
        }else{
            imagePicker = new ImagePicker(imgCategory, category.getCategoryImageDirection());
        }
    }
}

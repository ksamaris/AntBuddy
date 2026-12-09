package UI;

import Model.Category;
import Service.CategoryService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 *
 * @author kevin
 */
public class ModifyCategoryController {

    @FXML
    private AnchorPane apModifyCategoryBase;

    @FXML
    private Button btnCategoryChangeImage;

    @FXML
    private Button btnModifyCategoryCancel;

    @FXML
    private Button btnModifyCategorySave;

    @FXML
    private ImageView imgModifyCategory;

    @FXML
    private Pane pnModifyCategoryDescriptionBase;

    @FXML
    private Pane pnModifyCategoryFormBase;

    @FXML
    private Pane pnModifyImageCategoryBase;

    @FXML
    private TextArea taModifyCategoryDescription;

    @FXML
    private TextField txtModifyCategoryName;
    
    private CategoryService categoryService = new CategoryService();
    private ImagePicker imagePicker;
    private String categoryID;
    private String categoryImagePath;


    @FXML
    void handleAddCategoryCancel(ActionEvent event) {
        
    }

    @FXML
    void handleCategorySave(ActionEvent event) {

    }

    @FXML
    void handleChangeImageModifyCategory(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert apModifyCategoryBase != null : "fx:id=\"apModifyCategoryBase\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert btnCategoryChangeImage != null : "fx:id=\"btnCategoryChangeImage\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert btnModifyCategoryCancel != null : "fx:id=\"btnModifyCategoryCancel\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert btnModifyCategorySave != null : "fx:id=\"btnModifyCategorySave\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert imgModifyCategory != null : "fx:id=\"imgModifyCategory\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert pnModifyCategoryDescriptionBase != null : "fx:id=\"pnModifyCategoryDescriptionBase\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert pnModifyCategoryFormBase != null : "fx:id=\"pnModifyCategoryFormBase\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert pnModifyImageCategoryBase != null : "fx:id=\"pnModifyImageCategoryBase\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert taModifyCategoryDescription != null : "fx:id=\"taModifyCategoryDescription\" was not injected: check your FXML file 'ModifyCategory.fxml'.";
        assert txtModifyCategoryName != null : "fx:id=\"txtModifyCategoryName\" was not injected: check your FXML file 'ModifyCategory.fxml'.";

        if (CategoriesController.selectedCategoryCard != null) {
            setCategoryData(CategoriesController.selectedCategoryCard);
        }
    }
        
    public void setCategoryData(Category c) {
        categoryID = c.getCategoryID();
        categoryImagePath = c.getCategoryImageDirection();

        if (categoryImagePath == null || categoryImagePath.isEmpty()) {
            imagePicker = new ImagePicker(imgModifyCategory, "system/CategoryDefault.png");
        } else {
            imagePicker = new ImagePicker(imgModifyCategory, categoryImagePath);
        }
        txtModifyCategoryName.setText(c.getCategoryName());
        taModifyCategoryDescription.setText(c.getCategoryDescription());
    }
}


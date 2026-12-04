package UI;

/**
 *
 * @author kevin
 */

import Model.Category;
import Model.Product;
import Service.CategoryService;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

public class AddCategoryController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnAddCategoryCancel;

    @FXML
    private Button btnCategoryChooseImage;

    @FXML
    private Button btnCategorySave;

    @FXML
    private ImageView imgCategory;

    @FXML
    private AnchorPane pnAddCategoryBase;

    @FXML
    private Pane pnAddCategoryFormBase;

    @FXML
    private Pane pnCategoryDescriptionBase;

    @FXML
    private Pane pnImageCategoryBase;

    @FXML
    private TextArea taCategoryDescription;
    
    @FXML
    private TextField txtCategoryID;

    @FXML
    private TextField txtCategoryName;
    
    @FXML
    void handleAddCategoryCancel(ActionEvent event) {
        BaseMenuController.navigateTo("/fxml/Categories.fxml");
    }

    @FXML
    void handleCategorySave(ActionEvent event) {
        boolean confirm = false;
        try {
            Category category = new Category();
        
            category.setCategoryID(txtCategoryID.getText().trim());
            category.setCategoryName(txtCategoryName);
            category.setCategoryDescription(taCategoryDescription.getText().trim());
            
            confirm = true;
        } catch (Exception e) {
            new Alert(Alert.AlertType.WARNING, "Prices and stock must be numbers").show();
        }
        
        if(confirm == true){
            BaseMenuController.navigateTo("/fxml/Categories.fxml");
        }
        
    }

    @FXML
    void initialize() {
        assert btnAddCategoryCancel != null : "fx:id=\"btnAddCategoryCancel\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert btnCategoryChooseImage != null : "fx:id=\"btnCategoryChooseImage\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert btnCategorySave != null : "fx:id=\"btnCategorySave\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert imgCategory != null : "fx:id=\"imgCategory\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert pnAddCategoryBase != null : "fx:id=\"pnAddCategoryBase\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert pnAddCategoryFormBase != null : "fx:id=\"pnAddCategoryFormBase\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert pnCategoryDescriptionBase != null : "fx:id=\"pnCategoryDescriptionBase\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert pnImageCategoryBase != null : "fx:id=\"pnImageCategoryBase\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert taCategoryDescription != null : "fx:id=\"taCategoryDescription\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert txtCategoryID != null : "fx:id=\"txtCategoryID\" was not injected: check your FXML file 'AddCategory.fxml'.";
        assert txtCategoryName != null : "fx:id=\"txtCategoryName\" was not injected: check your FXML file 'AddCategory.fxml'.";
        
    }
    
}
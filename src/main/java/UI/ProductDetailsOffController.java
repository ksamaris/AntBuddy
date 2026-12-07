package UI;

import Model.Product;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

/**
 *
 * @author kevin
 */
public class ProductDetailsOffController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView imgProductDetailsOff;
    
    private ImagePicker imagePicker;

    @FXML
    void initialize() {
        assert imgProductDetailsOff != null : "fx:id=\"imgProductDetailsOff\" was not injected: check your FXML file 'ProductDetailsOff.fxml'.";
        
    }
    
    public void setImageProductDetailsOff() {
        imagePicker = new ImagePicker(imgProductDetailsOff,"system/ProductDetailsOff.jpeg");
    }
}

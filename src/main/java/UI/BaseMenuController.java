package UI;

/**
 *
 * @author kevin
 */

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import java.util.List;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;

public class BaseMenuController {

    @FXML
    private Button btnDashboard;
    
    @FXML
    private Button btnCategorias;

    @FXML
    private Button btnInventario;

    @FXML
    private Button btnMovimientos;

    @FXML
    private Button btnSalir;

    @FXML
    private StackPane contentArea;

    @FXML
    private Label lblLogo;
    
    private static BaseMenuController instance;
    
    private List<Button> menuButtons;

    private static final String BASE_STYLE =
            "-fx-shape: 'M 24,12 L 204,12 A 12,12 0 0 0 216,0 L 216,72 A 12,12 0 0 0 204,60 "
            + "L 24,60 A 24,24 0 0 1 0,36 A 24,24 0 0 1 24,12 Z'; "
            + "-fx-alignment: CENTER-LEFT; -fx-padding: 0 16 0 24; "
            + "-fx-font-size: 14px; -fx-cursor: hand; ";

    private static final String STYLE_ACTIVE =
            BASE_STYLE + "-fx-background-color: #FCF6DB; -fx-text-fill: #744A1E; -fx-font-weight: bold;";

    private static final String STYLE_NORMAL =
            BASE_STYLE + "-fx-background-color: transparent; -fx-text-fill: #FCF6DB; -fx-font-weight: normal;";
    
    @FXML
    void handleDashboard(ActionEvent event) {
        openFxml(btnDashboard, "/fxml/DashBoard.fxml");
    }

    @FXML
    void handleCategorias(ActionEvent event) {
        openFxml(btnCategorias, "/fxml/Categories.fxml");
    }

    @FXML
    void handleInventario(ActionEvent event) {
        openFxml(btnInventario, "/fxml/Inventory.fxml");
    }

    @FXML
    void handleMovimientos(ActionEvent event) {
        openFxml(btnMovimientos, "/fxml/Movements.fxml");
    }

    @FXML
    void handleSalir(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void initialize() {
        instance = this;
        
        assert btnCategorias != null : "fx:id=\"btnCategorias\" was not injected: check your FXML file 'BaseMenu.fxml'.";
        assert btnInventario != null : "fx:id=\"btnInventario\" was not injected: check your FXML file 'BaseMenu.fxml'.";
        assert btnMovimientos != null : "fx:id=\"btnMovimientos\" was not injected: check your FXML file 'BaseMenu.fxml'.";
        assert btnSalir != null : "fx:id=\"btnSalir\" was not injected: check your FXML file 'BaseMenu.fxml'.";
        assert contentArea != null : "fx:id=\"contentArea\" was not injected: check your FXML file 'BaseMenu.fxml'.";
        assert lblLogo != null : "fx:id=\"lblLogo\" was not injected: check your FXML file 'BaseMenu.fxml'.";

        menuButtons = List.of(btnDashboard, btnInventario, btnCategorias, btnMovimientos);
        openFxml(btnDashboard, "/fxml/DashBoard.fxml");
    }
    
    
    private void openSection(Button button, String name) {
        setActive(button);
        showView(new Label(name + ": pantalla pendiente"));
    }

    private void setActive(Button active) {
        for (Button button : menuButtons) {
            button.setStyle(STYLE_NORMAL);
        }
        active.setStyle(STYLE_ACTIVE);
    }

    private void showView(Node view) {
        contentArea.getChildren().setAll(view);
    }
    
        private void openFxml(Button button, String path) {
        setActive(button);
        try {
            showView(FXMLLoader.load(getClass().getResource(path)));
        } catch (IOException e) {
            showView(new Label("No se pudo cargar la pantalla: " + path));
            e.printStackTrace();
        }
    }
    
    public static void navigateTo(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(
                BaseMenuController.class.getResource(fxmlPath)
            );

            Parent view = loader.load();

            instance.contentArea.getChildren().setAll(view);

        } catch (IOException e) {
            e.printStackTrace();

            instance.contentArea.getChildren().setAll(
                new Label("Error al cargar la pantalla")
            );
        }
    }
}

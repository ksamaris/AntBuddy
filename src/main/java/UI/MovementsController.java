package UI;

import Model.Movement;
import Service.MovementService;
import java.io.File;
import java.time.format.DateTimeFormatter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 *
 * @author kevin
 */
public class MovementsController {

    @FXML
    private AnchorPane apMovementsBase;

    @FXML
    private Button btnNewPurchase;

    @FXML
    private Button btnNewSale;

    @FXML
    private TableColumn<Movement, Long> colMovementCode;

    @FXML
    private TableColumn<Movement, java.time.LocalDateTime> colMovementDate;

    @FXML
    private TableColumn<Movement, String> colMovementOperation;

    @FXML
    private TableColumn<Movement, Integer> colMovementProducts;

    @FXML
    private TableColumn<Movement, String> colMovementResponsible;

    @FXML
    private TableColumn<Movement, String> colMovementType;

    @FXML
    private Pane pnMovementsTableBase;

    @FXML
    private TableView<Movement> tblMovements;

    @FXML
    private TextField txtSearchMovements;

    private MovementService movementService;

    @FXML
    void handleFilter(ActionEvent event) {

    }

    @FXML
    void initialize() {
        movementService = new MovementService();

        assert apMovementsBase != null : "fx:id=\"apMovementsBase\" was not injected: check your FXML file 'Movements.fxml'.";
        assert btnNewPurchase != null : "fx:id=\"btnNewPurchase\" was not injected: check your FXML file 'Movements.fxml'.";
        assert btnNewSale != null : "fx:id=\"btnNewSale\" was not injected: check your FXML file 'Movements.fxml'.";
        assert colMovementCode != null : "fx:id=\"colMovementCode\" was not injected: check your FXML file 'Movements.fxml'.";
        assert colMovementDate != null : "fx:id=\"colMovementDate\" was not injected: check your FXML file 'Movements.fxml'.";
        assert colMovementOperation != null : "fx:id=\"colMovementOperation\" was not injected: check your FXML file 'Movements.fxml'.";
        assert colMovementProducts != null : "fx:id=\"colMovementProducts\" was not injected: check your FXML file 'Movements.fxml'.";
        assert colMovementResponsible != null : "fx:id=\"colMovementResponsible\" was not injected: check your FXML file 'Movements.fxml'.";
        assert colMovementType != null : "fx:id=\"colMovementType\" was not injected: check your FXML file 'Movements.fxml'.";
        assert pnMovementsTableBase != null : "fx:id=\"pnMovementsTableBase\" was not injected: check your FXML file 'Movements.fxml'.";
        assert tblMovements != null : "fx:id=\"tblMovements\" was not injected: check your FXML file 'Movements.fxml'.";
        assert txtSearchMovements != null : "fx:id=\"txtSearchMovements\" was not injected: check your FXML file 'Movements.fxml'.";

        configureTableColumns();
        loadMovements();
    }

    private void configureTableColumns() {

        colMovementCode.setCellValueFactory(
                new PropertyValueFactory<>("movementCode")
        );

        colMovementType.setCellValueFactory(
                new PropertyValueFactory<>("movementType")
        );

        colMovementType.setCellFactory(column -> new MovementTypeCell());

        colMovementOperation.setCellValueFactory(
                new PropertyValueFactory<>("movementOperation")
        );

        colMovementProducts.setCellValueFactory(
                new PropertyValueFactory<>("movementProducts")
        );

        colMovementResponsible.setCellValueFactory(
                new PropertyValueFactory<>("movementResponsible")
        );

        colMovementDate.setCellValueFactory(
                new PropertyValueFactory<>("movementDate")
        );

        DateTimeFormatter formatter
                = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        colMovementDate.setCellFactory(column
                -> new TableCell<Movement, java.time.LocalDateTime>() {

            @Override
            protected void updateItem(
                    java.time.LocalDateTime date,
                    boolean empty) {

                super.updateItem(date, empty);

                if (empty || date == null) {
                    setText(null);
                } else {
                    setText(date.format(formatter));
                }
            }
        });
    }

    private void loadMovements() {

        ObservableList<Movement> movements
                = FXCollections.observableArrayList(
                        movementService.getMovements()
                );

        tblMovements.setItems(movements);
    }

    private class MovementTypeCell extends TableCell<Movement, String> {

        @Override
        protected void updateItem(String type, boolean empty) {
            super.updateItem(type, empty);

            if (empty || type == null) {
                setGraphic(null);
                setText(null);
                return;
            }

            String file = switch (type) {
                case "ENTRADA" ->
                    "Purchase.png";
                case "SALIDA" ->
                    "Sale.png";
                default ->
                    "Tools.png";
            };

            ImageView image = new ImageView(
                    new Image(new File("images/system/" + file).toURI().toString())
            );

            image.setFitWidth(60);
            image.setFitHeight(60);
            image.setPreserveRatio(true);

            setGraphic(image);
            setText(null);
        }
    }
}

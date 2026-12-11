package UI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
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
    private TableColumn<?, ?> colMovementCode;

    @FXML
    private TableColumn<?, ?> colMovementDate;

    @FXML
    private TableColumn<?, ?> colMovementOperation;

    @FXML
    private TableColumn<?, ?> colMovementProducts;

    @FXML
    private TableColumn<?, ?> colMovementResponsible;

    @FXML
    private TableColumn<?, ?> colMovementType;

    @FXML
    private Pane pnMovementsTableBase;

    @FXML
    private TableView<?> tblMovements;

    @FXML
    private TextField txtSearchMovements;

    @FXML
    void handleFilter(ActionEvent event) {

    }

    @FXML
    void initialize() {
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

    }

}


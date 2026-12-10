package UI;

import Model.Product;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 *
 * @author kevin
 */
public class DashboardController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private BarChart<?, ?> bchSalesOverLastDays;

    @FXML
    private Label lblInventoryStock;

    @FXML
    private Label lblInventoryStockLow;

    @FXML
    private Label lblInventoryValue;

    @FXML
    private LineChart<?, ?> lchMovements;

    @FXML
    private PieChart pchPaymentMethods;

    @FXML
    private TableView<?> tblProductStockLow;

    @FXML
    private TableColumn<Product, String> colProductName;

    @FXML
    private TableColumn<Product, Integer> colProductStock;

    @FXML
    private TableColumn<Product, Integer> colProductStockAlert;

    @FXML
    void initialize() {
        assert bchSalesOverLastDays != null : "fx:id=\"bchSalesOverLastDays\" was not injected: check your FXML file 'DashBoard.fxml'.";
        assert lblInventoryStock != null : "fx:id=\"lblInventoryStock\" was not injected: check your FXML file 'DashBoard.fxml'.";
        assert lblInventoryStockLow != null : "fx:id=\"lblInventoryStockLow\" was not injected: check your FXML file 'DashBoard.fxml'.";
        assert lblInventoryValue != null : "fx:id=\"lblInventoryValue\" was not injected: check your FXML file 'DashBoard.fxml'.";
        assert lchMovements != null : "fx:id=\"lchMovements\" was not injected: check your FXML file 'DashBoard.fxml'.";
        assert pchPaymentMethods != null : "fx:id=\"pchPaymentMethods\" was not injected: check your FXML file 'DashBoard.fxml'.";
        assert tblProductStockLow != null : "fx:id=\"tblProductStockLow\" was not injected: check your FXML file 'DashBoard.fxml'.";

    }

}

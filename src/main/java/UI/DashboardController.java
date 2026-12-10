package UI;

import Model.Product;
import Service.DashboardService;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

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
    private BarChart<String, Number> bchSalesOverLastDays;

    @FXML
    private Label lblInventoryStock;

    @FXML
    private Label lblInventoryStockLow;

    @FXML
    private Label lblInventoryValue;

    @FXML
    private LineChart<String, Number> lchMovements;

    @FXML
    private PieChart pchPaymentMethods;

    @FXML
    private TableView<Product> tblProductStockLow;

    private final DashboardService dashboardService = new DashboardService();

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
        colProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colProductStock.setCellValueFactory(new PropertyValueFactory<>("productStock"));

        colProductStockAlert.setCellValueFactory(new PropertyValueFactory<>("productStockAlert"));

        List<Product> lowStockProducts = dashboardService.getLowStockProducts();
        tblProductStockLow.setItems(FXCollections.observableArrayList(lowStockProducts));

        lblInventoryStock.setText(String.valueOf(dashboardService.getTotalStock()));
        lblInventoryStockLow.setText(String.valueOf(dashboardService.getLowStockCount()));
        lblInventoryValue.setText("$ " + String.valueOf(dashboardService.getInventoryValue()));

        loadSalesChart();
        loadPaymentMethodsChart();
        loadMovementsChart();
    }

    private void loadSalesChart() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();

        dashboardService.getSalesLast7Days().forEach((date, total) -> {
            series.getData().add(
                    new XYChart.Data<>(date.toString(), total)
            );
        });

        bchSalesOverLastDays.getData().setAll(series);
    }

    private void loadPaymentMethodsChart() {
        pchPaymentMethods.getData().clear();

        dashboardService.getSalesPaymentPercentage().forEach((method, percentage) -> {
            pchPaymentMethods.getData().add(
                    new PieChart.Data(method, percentage.doubleValue())
            );
        });
    }

    private void loadMovementsChart() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();

        dashboardService.getMovementQuantityByDay().forEach((date, quantity) -> {
            series.getData().add(
                    new XYChart.Data<>(date.toString(), quantity)
            );
        });

        lchMovements.getData().setAll(series);
    }
}

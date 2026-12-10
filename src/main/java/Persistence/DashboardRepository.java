package Persistence;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author kevin
 */
public class DashboardRepository {

    public int getTotalStock() {

        String sql = "SELECT COALESCE(SUM(product_stock), 0) "
                + "FROM app.product";

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println(
                    "ERROR retrieving total stock: " + e.getMessage()
            );
        }

        return 0;
    }

    public int getLowStockCount() {

        String sql = "SELECT COUNT(*) "
                + "FROM app.product "
                + "WHERE product_stock <= product_stock_alert";

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println(
                    "ERROR retrieving low stock count: " + e.getMessage()
            );
        }

        return 0;
    }

    public BigDecimal getInventoryValue() {

        String sql = "SELECT total_inventory_value "
                + "FROM reportes.v_inventory_value";

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal("total_inventory_value");
            }

        } catch (SQLException e) {
            System.err.println(
                    "ERROR retrieving inventory value: " + e.getMessage()
            );
        }

        return BigDecimal.ZERO;
    }

    public Map<LocalDate, BigDecimal> getSalesLast7Days() {

        String sql = "SELECT * FROM reportes.fn_sales_last_7_days()";

        Map<LocalDate, BigDecimal> sales = new LinkedHashMap<>();

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                LocalDate date = rs.getDate("sale_day").toLocalDate();
                BigDecimal total = rs.getBigDecimal("total_sales");

                sales.put(date, total);
            }

        } catch (SQLException e) {
            System.err.println(
                    "ERROR retrieving sales from last 7 days: " + e.getMessage()
            );
        }

        return sales;
    }

    public Map<String, BigDecimal> getSalesPaymentPercentage() {

        Map<String, BigDecimal> paymentMethods = new LinkedHashMap<>();

        String sql = "SELECT * FROM reportes.v_sales_payment_percentage";

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                paymentMethods.put(
                        rs.getString("payment_method"),
                        rs.getBigDecimal("sales_percentage")
                );
            }

        } catch (SQLException e) {
            System.err.println("ERROR: " + e.getMessage());
        }

        return paymentMethods;
    }

    public Map<LocalDate, Long> getMovementQuantityByDay() {

        Map<LocalDate, Long> movements = new LinkedHashMap<>();

        String sql = "SELECT * FROM reportes.fn_movement_quantity_by_day()";

        try (Connection conn = new ConnectionDB().establishConnection(); 
                PreparedStatement ps = conn.prepareStatement(sql); 
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LocalDate date = rs.getDate("movement_day").toLocalDate();
                long quantity = rs.getLong("total_quantity");

                movements.put(date, quantity);
            }

        } catch (SQLException e) {
            System.err.println("ERROR retrieving movement quantity: " + e.getMessage());
        }

        return movements;
    }
}

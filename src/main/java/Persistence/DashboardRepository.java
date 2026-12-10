package Persistence;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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

        try (Connection conn = new ConnectionDB().establishConnection(); 
                PreparedStatement ps = conn.prepareStatement(sql); 
                ResultSet rs = ps.executeQuery()) {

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
}

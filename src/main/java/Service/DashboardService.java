package Service;

import Model.Product;
import Persistence.DashboardRepository;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author kevin
 */
public class DashboardService {

    private final DashboardRepository dashboardRepository;

    public DashboardService() {
        this.dashboardRepository = new DashboardRepository();
    }

    public List<Product> getLowStockProducts() {
        return dashboardRepository.getLowStockProducts();
    }

    public int getTotalStock() {
        return dashboardRepository.getTotalStock();
    }

    public int getLowStockCount() {
        return dashboardRepository.getLowStockCount();
    }

    public BigDecimal getInventoryValue() {
        return dashboardRepository.getInventoryValue();
    }
}

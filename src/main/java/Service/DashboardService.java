package Service;

import Model.Product;
import Persistence.DashboardRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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

    public Map<LocalDate, BigDecimal> getSalesLast7Days() {
        return dashboardRepository.getSalesLast7Days();
    }

    public Map<String, BigDecimal> getSalesPaymentPercentage() {
        return dashboardRepository.getSalesPaymentPercentage();
    }

    public Map<LocalDate, Long> getMovementQuantityByDay() {
        return dashboardRepository.getMovementQuantityByDay();
    }
}

package Service;

import Model.Category;
import Persistence.CategoryRepository;
import java.util.List;

/**
 *
 * @author kevin
 */
public class CategoryService {

    CategoryRepository categoriesrepository = new CategoryRepository();

    /**
     * List the data returned in the getCategories method of CategoryRepository.
     *
     * @return Returns an object that stores the data returned from the
     * getProducts method of ProductRepository.
     */
    public List<Category> listProductsTable() {
        return categoriesrepository.getCategories();
    }

    /**
     * Validates that the category has the required data.
     *
     * @param c the category to validate.
     * @return an error message, or null if the category is valid.
     */
    public String validateCategory(Category c) {
        if (c.getCategoryName() == null || c.getCategoryName().trim().isEmpty()) {
            return "The category name is required";
        }

        if (c.getCategoryStock() < 0) {
            return "The stock of the category cannot be negative";
        }

        return null;
    }
}

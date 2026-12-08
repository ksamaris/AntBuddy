package Service;

import Model.Category;
import Persistence.CategoryRepository;
import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author kevin
 */
public class CategoryService {

    private final ImageService imageService = new ImageService();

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

    /**
     * Validates and saves a new category.
     *
     * @param c the category to save.
     * @return a message describing the result.
     */
    public String saveCategory(Category c, File image) {
        String error = validateCategory(c);

        if (error != null) {
            return error;
        }

        try {
            if (image != null) {
                c.setCategoryImageDirection(
                        imageService.saveCategoryImage(image, c.getCategoryID()));
            }
        } catch (IOException e) {
            return "The image could not be saved";
        }

        if (categoriesrepository.insertCategory(c)) {
            return "Category successfully saved";
        }

        return "The category could not be saved";
    }

    /**
     * Validates and updates an existing category.
     *
     * @param c the category with the new information.
     * @return a message describing the result.
     */
    public String updateCategory(Category c) {
        if (c.getCategoryID() == null || c.getCategoryID().trim().isEmpty()) {
            return "The ID is required to update a category";
        }

        String error = validateCategory(c);

        if (error != null) {
            return error;
        }

        if (categoriesrepository.updateCategory(c)) {
            return "Category successfully updated";
        }

        return "The category could not be updated";
    }

    /**
     * Deletes a category, only if it has no products.
     *
     * @param categoryID the ID of the category to delete.
     * @return a message describing the result.
     */
    public String deleteCategory(String categoryID) {
        if (categoryID == null || categoryID.trim().isEmpty()) {
            return "The ID is required to delete a category";
        }

        if (categoriesrepository.deleteCategory(categoryID)) {
            return "Category successfully deleted";
        }

        return "The category could not be deleted";
    }
}

package Persistence;

import Model.Category;
import Model.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kevin
 */
public class CategoryRepository {

    /**
     * Search for the categories stored in the database using an SQL statement
     * and save them in the category list.
     *
     * @return returns the productslist list.
     */
    public List<Category> getCategories() {

        ConnectionDB objcon = new ConnectionDB();

        String sql = "SELECT * FROM app.category;";

        List<Category> categorieslist = new ArrayList<>();

        try (Connection conn = objcon.establishConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Category category = new Category();

                category.setCategoryID(rs.getString(1));
                category.setCategoryName(rs.getString(2));

                categorieslist.add(category);
            }

        } catch (SQLException e) {
            System.err.println("ERROR : " + e.toString());
        }

        return categorieslist;
    }

    /**
     * Inserts a new category into the database.
     *
     * @param c the category to save.
     * @return true if the category was inserted, false otherwise.
     */
    public boolean insertCategory(Category c) {
        String sql = "INSERT INTO app.category "
                + "(category_name, category_stock, category_description, category_image_path) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCategoryName());
            ps.setInt(2, c.getCategoryStock());
            ps.setString(3, c.getCategoryDescription());
            ps.setString(4, c.getCategoryImageDirection());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("ERROR: " + e);
            return false;
        }
    }

    public boolean updateCategory(Category c) {
        String sql = "UPDATE app.category SET "
                + "category_name = ?, category_stock = ?, "
                + "category_description = ?, category_image_path = ? "
                + "WHERE category_id = ?";

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCategoryName());
            ps.setInt(2, c.getCategoryStock());
            ps.setString(3, c.getCategoryDescription());
            ps.setString(4, c.getCategoryImageDirection());
            ps.setLong(5, Long.parseLong(c.getCategoryID()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("ERROR: " + e);
            return false;
        }
    }

    public boolean deleteCategory(String categoryID) {
        String sql = "DELETE FROM app.category WHERE category_id = ?";

        try (Connection conn = new ConnectionDB().establishConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, Long.parseLong(categoryID));
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("ERROR: " + e);
            return false;
        }
    }
}

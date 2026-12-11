package Model;

/**
 *
 * @author kevin
 */
public class Category {
    
    private String CategoryID;
    private String CategoryName;
    private int CategoryStock; 
    private String CategoryDescription;
    private String CategoryImageDirection;

    /**
     * Default constructor.
     */
    public Category() {
    }

    public Category(String CategoryID, String CategoryName, int CategoryStock, String CategoryDescription, String CategoryImageDirection) {
        this.CategoryID = CategoryID;
        this.CategoryName = CategoryName;
        this.CategoryStock = CategoryStock;
        this.CategoryDescription = CategoryDescription;
        this.CategoryImageDirection = CategoryImageDirection;
    }
    
    // --- Getters and Setters --

    public String getCategoryID() {
        return CategoryID;
    }

    public void setCategoryID(String CategoryID) {
        this.CategoryID = CategoryID;
    }

    public String getCategoryName() {
        return CategoryName;
    }

    public void setCategoryName(String CategoryName) {
        this.CategoryName = CategoryName;
    }

    public int getCategoryStock() {
        return CategoryStock;
    }

    public void setCategoryStock(int CategoryStock) {
        this.CategoryStock = CategoryStock;
    }

    public String getCategoryDescription() {
        return CategoryDescription;
    }

    public void setCategoryDescription(String CategoryDescription) {
        this.CategoryDescription = CategoryDescription;
    }

    public String getCategoryImageDirection() {
        return CategoryImageDirection;
    }

    public void setCategoryImageDirection(String CategoryImageDirection) {
        this.CategoryImageDirection = CategoryImageDirection;
    }    

    @Override
    public String toString() {
        return CategoryName;
    }
    
    
    
    /**
    * Checks if the product's category code or category name contains the searched text.
    *
    * @param text the searched text, in lowercase. If it is empty, the category always matches.
    * @return true if the category matches the search.
    */
    public boolean matches(String text){
        return CategoryID.toLowerCase().contains(text)
                || CategoryName.toLowerCase().contains(text);
    }
}

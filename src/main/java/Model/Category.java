package Model;

/**
 *
 * @author kevin
 */
public class Category {
    
    private String CodeCategory;
    private String NameCategory;
    private int StockCategory; 
    private String DescriptionCategory;

    /**
     * Default constructor.
     */
    public Category() {
    }

    public Category(String CodeCategory, String NameCategory, int StockCategory, String DescriptionCategory) {
        this.CodeCategory = CodeCategory;
        this.NameCategory = NameCategory;
        this.StockCategory = StockCategory;
        this.DescriptionCategory = DescriptionCategory;
    }
    
    // --- Getters and Setters --

    public String getCodeCategory() {
        return CodeCategory;
    }

    public void setCodeCategory(String CodeCategory) {
        this.CodeCategory = CodeCategory;
    }

    public String getNameCategory() {
        return NameCategory;
    }

    public void setNameCategory(String NameCategory) {
        this.NameCategory = NameCategory;
    }

    public int getStockCategory() {
        return StockCategory;
    }

    public void setStockCategory(int StockCategory) {
        this.StockCategory = StockCategory;
    }

    public String getDescriptionCategory() {
        return DescriptionCategory;
    }

    public void setDescriptionCategory(String DescriptionCategory) {
        this.DescriptionCategory = DescriptionCategory;
    }

    @Override
    public String toString() {
        return NameCategory;
    }
    
    
    
    /**
    * Checks if the product's category code or category name contains the searched text.
    *
    * @param text the searched text, in lowercase. If it is empty, the category always matches.
    * @return true if the category matches the search.
    */
    public boolean matches(String text){
        return CodeCategory.toLowerCase().contains(text)
                || NameCategory.toLowerCase().contains(text);
    }
}

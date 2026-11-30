/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author kevin
 */
public class Product {
    
    private String CodeProduct;
    private String NameProduct;
    private double PriceSaleProduct;
    private String CategoryProduct;
    private int StockProduct;
    private int StockAlertProduct;
    

    /**
     * Default constructor.
     */
    public Product() {
    }

    public Product(String CodeProduct, String NameProduct, double PriceSaleProduct, String CategoryProduct, int StockProduct, int StockAlertProduct) {
        this.CodeProduct = CodeProduct;
        this.NameProduct = NameProduct;
        this.PriceSaleProduct = PriceSaleProduct;
        this.CategoryProduct = CategoryProduct;
        this.StockProduct = StockProduct;
        this.StockAlertProduct = StockAlertProduct;
    }

    // --- Getters and Setters --

    public String getCodeProduct() {
        return CodeProduct;
    }

    public void setCodeProduct(String CodeProduct) {
        this.CodeProduct = CodeProduct;
    }

    public String getNameProduct() {
        return NameProduct;
    }

    public void setNameProduct(String NameProduct) {
        this.NameProduct = NameProduct;
    }

    public double getPriceSaleProduct() {
        return PriceSaleProduct;
    }

    public void setPriceSaleProduct(double PriceSaleProduct) {
        this.PriceSaleProduct = PriceSaleProduct;
    }

    public String getCategoryProduct() {
        return CategoryProduct;
    }

    public void setCategoryProduct(String CategoryProduct) {
        this.CategoryProduct = CategoryProduct;
    }

    public int getStockProduct() {
        return StockProduct;
    }

    public void setStockProduct(int StockProduct) {
        this.StockProduct = StockProduct;
    }

    public int getStockAlertProduct() {
        return StockAlertProduct;
    }

    public void setStockAlertProduct(int StockAlertProduct) {
        this.StockAlertProduct = StockAlertProduct;
    }
    
    public boolean isLowStock() {
        return StockProduct <= StockAlertProduct;
    }
    
    /**
    * Checks if the product's GTIN, name or category contains the searched text.
    *
    * @param text the searched text, in lowercase. If it is empty, the product always matches.
    * @return true if the product matches the search.
    */
    public boolean matches(String text){
        return CodeProduct.toLowerCase().contains(text)
                || NameProduct.toLowerCase().contains(text)
                || CategoryProduct.toLowerCase().contains(text);
    }
}
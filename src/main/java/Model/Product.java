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
    private String CategoryProduct;
    private String ProductBarcode;
    private String NameProduct;
    private int StockProduct;
    private int StockAlertProduct;
    private String ProductDescription;
    private String ImageDirectionProduct;
    private double ProductPriceCost;
    private double PriceSaleProduct;
    
    /**
     * Default constructor.
     */
    public Product() {
    }

    public Product(String CodeProduct, String CategoryProduct, String ProductBarcode, String NameProduct, int StockProduct, int StockAlertProduct, String ProductDescription, String ImageDirectionProduct, double ProductPriceCost, double PriceSaleProduct) {
        this.CodeProduct = CodeProduct;
        this.CategoryProduct = CategoryProduct;
        this.ProductBarcode = ProductBarcode;
        this.NameProduct = NameProduct;
        this.StockProduct = StockProduct;
        this.StockAlertProduct = StockAlertProduct;
        this.ProductDescription = ProductDescription;
        this.ImageDirectionProduct = ImageDirectionProduct;
        this.ProductPriceCost = ProductPriceCost;
        this.PriceSaleProduct = PriceSaleProduct;
    }

    // --- Getters and Setters --

    public String getCodeProduct() {
        return CodeProduct;
    }

    public void setCodeProduct(String CodeProduct) {
        this.CodeProduct = CodeProduct;
    }

    public String getCategoryProduct() {
        return CategoryProduct;
    }

    public void setCategoryProduct(String CategoryProduct) {
        this.CategoryProduct = CategoryProduct;
    }

    public String getProductBarcode() {
        return ProductBarcode;
    }

    public void setProductBarcode(String ProductBarcode) {
        this.ProductBarcode = ProductBarcode;
    }

    public String getNameProduct() {
        return NameProduct;
    }

    public void setNameProduct(String NameProduct) {
        this.NameProduct = NameProduct;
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

    public String getProductDescription() {
        return ProductDescription;
    }

    public void setProductDescription(String ProductDescription) {
        this.ProductDescription = ProductDescription;
    }

    public String getImageDirectionProduct() {
        return ImageDirectionProduct;
    }

    public void setImageDirectionProduct(String ImageDirectionProduct) {
        this.ImageDirectionProduct = ImageDirectionProduct;
    }

    public double getProductPriceCost() {
        return ProductPriceCost;
    }

    public void setProductPriceCost(double ProductPriceCost) {
        this.ProductPriceCost = ProductPriceCost;
    }

    public double getPriceSaleProduct() {
        return PriceSaleProduct;
    }

    public void setPriceSaleProduct(double PriceSaleProduct) {
        this.PriceSaleProduct = PriceSaleProduct;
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
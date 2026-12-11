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
    
    private String ProductID;
    private String ProductCategoryID;
    private String ProductBarcode;
    private String ProductName;
    private int ProductStock;
    private int ProductStockAlert;
    private long ProductUnitMeasureID;
    private String ProductUnitMeasureName;
    private String ProductDescription;
    private String ProductImageDirection;
    private double ProductPriceCost;
    private double ProductPriceSale;
    
    /**
     * Default constructor.
     */
    public Product() {
    }

    public Product(String ProductID, String ProductCategoryID, String ProductBarcode, String ProductName, int ProductStock, int ProductStockAlert, long ProductUnitMeasureID, String ProductUnitMeasureName, String ProductDescription, String ProductImageDirection, double ProductPriceCost, double ProductPriceSale) {
        this.ProductID = ProductID;
        this.ProductCategoryID = ProductCategoryID;
        this.ProductBarcode = ProductBarcode;
        this.ProductName = ProductName;
        this.ProductStock = ProductStock;
        this.ProductStockAlert = ProductStockAlert;
        this.ProductUnitMeasureID = ProductUnitMeasureID;
        this.ProductUnitMeasureName = ProductUnitMeasureName;
        this.ProductDescription = ProductDescription;
        this.ProductImageDirection = ProductImageDirection;
        this.ProductPriceCost = ProductPriceCost;
        this.ProductPriceSale = ProductPriceSale;
    }

    // --- Getters and Setters --

    public String getProductID() {
        return ProductID;
    }

    public void setProductID(String ProductID) {
        this.ProductID = ProductID;
    }

    public String getProductCategoryID() {
        return ProductCategoryID;
    }

    public void setProductCategoryID(String ProductCategoryID) {
        this.ProductCategoryID = ProductCategoryID;
    }

    public String getProductBarcode() {
        return ProductBarcode;
    }

    public void setProductBarcode(String ProductBarcode) {
        this.ProductBarcode = ProductBarcode;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    public int getProductStock() {
        return ProductStock;
    }

    public void setProductStock(int ProductStock) {
        this.ProductStock = ProductStock;
    }

    public int getProductStockAlert() {
        return ProductStockAlert;
    }

    public void setProductStockAlert(int ProductStockAlert) {
        this.ProductStockAlert = ProductStockAlert;
    }

    public long getProductUnitMeasureID() {
        return ProductUnitMeasureID;
    }

    public void setProductUnitMeasureID(long productUnitMeasureID) {
        this.ProductUnitMeasureID = productUnitMeasureID;
    }

    public String getProductUnitMeasureName() {
        return ProductUnitMeasureName;
    }

    public void setProductUnitMeasureName(String ProductUnitMeasureName) {
        this.ProductUnitMeasureName = ProductUnitMeasureName;
    }
    
    public String getProductDescription() {
        return ProductDescription;
    }

    public void setProductDescription(String ProductDescription) {
        this.ProductDescription = ProductDescription;
    }

    public String getProductImageDirection() {
        return ProductImageDirection;
    }

    public void setProductImageDirection(String ProductImageDirection) {
        this.ProductImageDirection = ProductImageDirection;
    }

    public double getProductPriceCost() {
        return ProductPriceCost;
    }

    public void setProductPriceCost(double ProductPriceCost) {
        this.ProductPriceCost = ProductPriceCost;
    }

    public double getProductPriceSale() {
        return ProductPriceSale;
    }

    public void setProductPriceSale(double ProductPriceSale) {
        this.ProductPriceSale = ProductPriceSale;
    }
    
    /**
     * Checks if the product's GTIN, name or category contains the searched text.
     *
     * @param text the searched text, in lowercase. If it is empty, the product always matches.
     * @return true if the product matches the search.
     */
    public boolean matches(String text) {
        return ProductID.toLowerCase().contains(text)
                || ProductName.toLowerCase().contains(text)
                || ProductCategoryID.toLowerCase().contains(text);
    }
}
package com.pluralsight.NorthwindTradersAPI.models;

public class Product {
    public Integer  productId;
    public String productName;
    public Double  unitPrice;
    public Integer categoryID;

    public Product () {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
    }



    public String getProductName() {
        return productName;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public Integer getProductId() {
        return productId;
    }
    public Integer getCategoryID(){
        return categoryID;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setCategoryID(Integer categoryID) {
        this.categoryID = categoryID;
    }

    public void setProductID(int productID) {
    }
}

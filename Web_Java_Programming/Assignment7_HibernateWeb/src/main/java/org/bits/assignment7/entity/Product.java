package org.bits.assignment7.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

    @EmbeddedId
    ProductId pid;

    @ManyToOne
    @JoinColumn(name = "categoryId", insertable = false, updatable = false, nullable = false)
    Category primaryCategory;

    @Column(name = "productsname")
    String productName;

    @Column(name = "productsdescription")
    String productDescription;

    @Column(name = "productsimageurl")
    String productImageUrl;

    @Column(name = "productsprice")
    float productPrice;

    public Product() {
        super();
    }

    public Product(ProductId pid, String productName, String productDescription, String productImageUrl, float productPrice) {
        super();
        this.pid = pid;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productImageUrl = productImageUrl;
        this.productPrice = productPrice;
    }

    public Category getPrimaryCategory() {
        return primaryCategory;
    }

    public void setPrimaryCategory(Category primaryCategory) {
        this.primaryCategory = primaryCategory;
    }

    public ProductId getPid() {
        return pid;
    }

    public void setPid(ProductId pid) {
        this.pid = pid;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductImageUrl() {
        return productImageUrl;
    }

    public void setProductImageUrl(String productImageUrl) {
        this.productImageUrl = productImageUrl;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }
}

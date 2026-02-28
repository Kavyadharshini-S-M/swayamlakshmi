package com.example.swayamlakshmi;

public class Product {
    private String productId;
    private String name;
    private double price;
    private String shgId;
    private String description;
    private String imageUrl;

    public Product() {}

    public Product(String productId, String name, double price, String shgId, String description, String imageUrl) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.shgId = shgId;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getShgId() { return shgId; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
}

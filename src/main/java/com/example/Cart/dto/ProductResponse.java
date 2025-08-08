package com.example.Cart.dto;

import lombok.Data;

@Data
public class ProductResponse {
    private int productId;
    private int sellerId;
    private String sellerName;
    private String productName;
    private String productImageUrl;
    private double productPrice;
    private int stock;
}

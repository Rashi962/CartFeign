package com.example.Cart.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Transient;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private int productId;
    private int sellerId;
    private int quantity;

    @Transient
    private String productName;

    @Transient
    private double productPrice;

    @Transient
    private double sellerName;

    @Transient
    private String imageUrl;
}

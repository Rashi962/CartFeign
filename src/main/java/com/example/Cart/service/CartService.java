package com.example.Cart.service;

import com.example.Cart.dto.ProductDTO;
import com.example.Cart.entity.Cart;
import com.example.Cart.dto.ProductResponse;

import com.example.Cart.entity.CartItem;

public interface CartService {
//    Cart getCartByCustomerId(int customerId);
    Cart addItemToCart(String customerEmail, CartItem item);
    Cart removeItemFromCart(String customerEmail, int productId, int sellerId);
    void clearCart(String customerEmail);

    ProductDTO fetchProductDetails(int sellerId,int productId);

    Cart getCartByCustomerEmail(String customerEmail);
}

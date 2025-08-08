package com.example.Cart.service.impl;

import com.example.Cart.client.ProductClient;
import com.example.Cart.dto.ProductDTO;
import com.example.Cart.entity.Cart;
import com.example.Cart.repository.CartRepository;
import com.example.Cart.service.CartService;
import com.example.Cart.entity.CartItem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductClient productClient;

    @Override
    public Cart addItemToCart(String customerEmail, CartItem item) {
        Cart cart = cartRepository.findByCustomerEmail(customerEmail)
                .orElse(new Cart(null, customerEmail, new ArrayList<>()));
        boolean found = false;
        for (CartItem existingItem : cart.getItems()) {
            if (existingItem.getProductId() == item.getProductId()
                    && existingItem.getSellerId() == item.getSellerId()) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                found = true;
                break;
            }
        }
        if (!found) {
            cart.getItems().add(item);
        }
        return cartRepository.save(cart);
    }

    @Override
    public Cart removeItemFromCart(String customerEmail, int productId, int sellerId) {
        Optional<Cart> cartOptional = cartRepository.findByCustomerEmail(customerEmail);
        if (cartOptional.isEmpty()) return null;

        Cart cart = cartOptional.get();
        cart.getItems().removeIf(item ->
                item.getProductId() == productId && item.getSellerId() == sellerId);

        return cartRepository.save(cart);
    }

    @Override
    public void clearCart(String customerEmail) {
        cartRepository.findByCustomerEmail(customerEmail).ifPresent(cart -> {
            cart.getItems().clear();
            cartRepository.save(cart);
        });
    }

    @Override
     public ProductDTO fetchProductDetails(int sellerId ,int productId) {
        ProductDTO productDTO=productClient.getDetailsBySellerIdAndProductId(sellerId ,productId);
        return productDTO;
    }

    @Override
    public Cart getCartByCustomerEmail(String customerEmail) {
        return cartRepository.findByCustomerEmail(customerEmail).get();
    }
}

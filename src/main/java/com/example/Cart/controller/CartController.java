package com.example.Cart.controller;

import com.example.Cart.dto.ProductDTO;
import com.example.Cart.entity.Cart;
import com.example.Cart.event.CartCheckoutEvent;
import com.example.Cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import com.example.Cart.entity.CartItem;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;
    @Autowired
    private KafkaTemplate<String, CartCheckoutEvent> kafkaTemplate;

    @GetMapping("/get")
    public List<ProductDTO> getCart(@RequestHeader("X-Customer-Email") String customerEmail) {
        Cart cart=cartService.getCartByCustomerEmail(customerEmail);
        List<ProductDTO> carts=new ArrayList<>();
        for(CartItem cartItem:cart.getItems()){
            ProductDTO productDTO=cartService.fetchProductDetails(cartItem.getSellerId(),cartItem.getProductId());
            carts.add(productDTO);
        }
        return carts;
    }

    @PostMapping("/add")
    public Cart addItem(@RequestHeader("X-Customer-Email") String customerEmail, @RequestBody CartItem item) {
        return cartService.addItemToCart(customerEmail, item);
    }

    @DeleteMapping("/{customerEmail}/remove")
    public Cart removeItem(@RequestHeader("X-Customer-Email") String customerEmail,
                           @RequestParam int productId,
                           @RequestParam int sellerId) {
        return cartService.removeItemFromCart(customerEmail, productId, sellerId);
    }

    @DeleteMapping("/{customerEmail}/clear")
    public void clearCart(@RequestHeader("X-Customer-Email") String customerEmail) {
        cartService.clearCart(customerEmail);
    }

    @PostMapping("/{customerEmail}/checkout")
    public ResponseEntity<String> checkout(@RequestHeader("X-Customer-Email") String customerEmail) {
        Cart cart = cartService.getCartByCustomerEmail(customerEmail);

        CartCheckoutEvent event = new CartCheckoutEvent(customerEmail, cart.getItems());
        kafkaTemplate.send("cart-checkout-topic", event);

        return ResponseEntity.ok("Checkout initiated for " + customerEmail);
    }

}

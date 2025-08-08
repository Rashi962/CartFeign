package com.example.Cart.event;

import com.example.Cart.entity.CartItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartCheckoutEvent {
    private String customerEmail;
    private List<CartItem> items;
}

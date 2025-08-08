package com.example.Cart.client;

import com.example.Cart.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "product-service", url = "http://10.20.4.10:8081/product")
public interface ProductClient {

    @GetMapping("/getDetailsBySellerIdAndProductId")
    ProductDTO getDetailsBySellerIdAndProductId(@RequestParam int sellerId, @RequestParam int productId);

//    @GetMapping("/{productId}")
//    ProductResponse getProductById(@PathVariable int productId);
}

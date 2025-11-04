package com.clickandcart.ecommercebackend.Controller;



import com.clickandcart.ecommercebackend.entity.Cart;
import com.clickandcart.ecommercebackend.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartRepository cartRepo;

    @GetMapping("/{id}")
    public Cart getCart(@PathVariable Long id) {
        return cartRepo.findById(id).orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) {
        return cartRepo.save(cart);
    }

    // Additional methods for update/delete
}
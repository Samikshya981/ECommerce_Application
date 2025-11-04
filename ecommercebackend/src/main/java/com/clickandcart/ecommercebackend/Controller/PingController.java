package com.clickandcart.ecommercebackend.Controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {
        @GetMapping("/")
    public String home() {
        return "E-Commerce Backend is running successfully ✅";
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong 🏓";
    }

}
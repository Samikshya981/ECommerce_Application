package com.clickandcart.ecommercebackend.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    private String username;
    private String email;
    private String password;
    // optional: you can omit role here because first user -> ADMIN, others -> USER
}

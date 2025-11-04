package com.clickandcart.ecommercebackend.entity;




import jakarta.persistence.*;
//import java.util.List;

@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

     private String username;



    //@OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    //private List<CartItem> items;

    // Constructors
    public Cart() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    //public List<CartItem> getItems() { return items; }
    //public void setItems(List<CartItem> items) { this.items = items; }
}

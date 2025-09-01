package com.csis231.api.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id", nullable = false)
    private Integer cartId;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private List<Product> products = new ArrayList<>();
    @ElementCollection
    private List<Integer> quantities = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        products.add(product);
        quantities.add(quantity);
    }

    public void removeItem(Product product) {
        int index = products.indexOf(product);
        if (index != -1) {
            products.remove(index);
            quantities.remove(index);
        }
    }

    // Getters and setters
    public Integer getCartId() {
        return cartId;
    }

    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<Integer> getQuantities() {
        return quantities;
    }

    public void setQuantities(List<Integer> quantities) {
        this.quantities = quantities;
    }

    // equals and hashCode methods
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cart cart = (Cart) o;
        return Objects.equals(cartId, cart.cartId) &&
                Objects.equals(products, cart.products) &&
                Objects.equals(quantities, cart.quantities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cartId, products, quantities);
    }
}

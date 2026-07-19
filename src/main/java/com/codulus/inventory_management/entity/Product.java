package com.codulus.inventory_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name="products",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {
                        "product_name",
                        "brand",
                        "category"
                })
        }
        )
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Column(name = "product_name",nullable = false)
    private String name;

    @NotBlank(message = "Product brand is required")
    @Column(nullable = false)
    private String brand;

    @NotBlank(message = "Product category is required")
    @Column(nullable = false)
    private String category;

    @Positive(message = "Price should be greater then 0")
    @Column(name = "price",nullable = false,precision = 10,scale = 2)
    private BigDecimal price;

    @Positive(message = "Quantity should be greater then 0")
    @Column(name = "quantity",nullable = false)
    private int quantity;

    @Column(name = "description")
    private String description;

    @CreationTimestamp
    @Column(name = "created_at",nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "last_updated_at",nullable = false)
    private LocalDateTime lastUpdatedAt;


    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", lastUpdatedAt=" + lastUpdatedAt +
                '}';
    }

    public Product(String name, String brand, String category, BigDecimal price, int quantity) {
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }
}

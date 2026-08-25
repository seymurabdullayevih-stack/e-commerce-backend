package e_commerce.first.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Products {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "description",columnDefinition = "TEXT")
    private String description; // tesvir

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "stock_quantity",nullable = false)
    private Integer stockQuantity;

    @Column(name = "slug",nullable = false)
    private String slug;

    @Column(name = "is_active",nullable = false)
    private Boolean isActive;

    @CreationTimestamp
    @Column(name = "created_at",updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "products")
    private List<CartItems> cartItems;

    @ManyToOne
    @JoinColumn(name = "category_id",nullable = false)
    private Categories categories;

    @OneToMany(mappedBy = "products")
    private List<Reviews> reviews;

    @OneToMany(mappedBy = "products")
    private List<ProductImages> productImages;

    @OneToMany(mappedBy = "products")
    private List<OrderItems> orderItems;

}

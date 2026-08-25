package e_commerce.first.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class Orders { // sebet

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private BigDecimal totalPrice;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt; // ne vaxt sifaris verildi

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "adresses_id",nullable = false)
    private Addresses adresses;

    @OneToMany(mappedBy = "orders")
    private List<OrderItems> orderItems;

    @OneToMany(mappedBy = "orders")
    private List<Payments> payments;

}

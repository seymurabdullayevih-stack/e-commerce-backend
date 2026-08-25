package e_commerce.first.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "andresses")
public class Addresses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "city",nullable = false)
    private String city;

    @Column(name = "street",nullable = false)
    private String street;

    @Column(name = "country",nullable = false)
    private String country;

    @Column(name = "is_default",nullable = false)
    private Boolean isDefault;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User users;

    @OneToMany(mappedBy = "adresses")
    private List<Orders> orders;


}

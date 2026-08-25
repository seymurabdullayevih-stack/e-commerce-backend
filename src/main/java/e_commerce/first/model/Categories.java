package e_commerce.first.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "catagories")
public class Categories {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",nullable = false,unique = true)
    private String name;

    @Column(name = "slug",nullable = false)
    private String slug;

    @Column(name = "image_url",nullable = false)
    private String imageUrl;

    @ManyToOne // subcategory
    @JoinColumn(name = "parent_id")
    private Categories parent;

    @OneToMany(mappedBy = "parent")  // Main category
    private List<Categories> children;

    @OneToMany(mappedBy = "categories")
    private List<Products> products;

}

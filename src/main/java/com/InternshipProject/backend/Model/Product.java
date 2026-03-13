package com.InternshipProject.backend.Model;


import jakarta.persistence.*;
import lombok.*;
//import jakarta.validation.constraints.Min;
import java.math.BigDecimal;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true,nullable = false)
    private String sku;
//    @Min(0)
    private int quantity;
    private BigDecimal price;
    private String category;
    private String description;
    private String image;
    public boolean isAvailable(){
        return quantity>0;
    }
}

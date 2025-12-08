package com.example.zwigato.model;


import com.example.zwigato.utility.enums.FoodCategory;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class MenuItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dish_name", nullable = false)
    private String name;

    @Column
    private int price;

    @Column
    private boolean isVeg;

    @Column
    @Enumerated(EnumType.STRING)
    private FoodCategory category;

//    relationship
    @OneToMany(mappedBy = "menuItems")
    @JsonIgnore
    List<OrderItems> orderItems;

    @ManyToMany
    @JoinTable
    private List<Restaurant> restaurants;
}

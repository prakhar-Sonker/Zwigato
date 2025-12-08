package com.example.zwigato.model;


import com.example.zwigato.utility.enums.Gender;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 10)
    private String mobNo;

    @Enumerated(EnumType.STRING)
    @Column
    private Gender gender;

//    relationship will be here
}

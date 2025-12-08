package com.example.zwigato.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String houseNo;

    @Column
    private int pincode;

    @Column
    private String city;

    @Column
    private String state;

//    relationships

}

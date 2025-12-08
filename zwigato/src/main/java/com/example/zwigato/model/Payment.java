package com.example.zwigato.model;

import com.example.zwigato.utility.enums.PaymentMethod;
import com.example.zwigato.utility.enums.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private double price;

    @Column
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Column
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Column
    @CreationTimestamp
    private Date createdAt;

    @OneToOne
    @JoinColumn(name = "order_id")   // foreign key stored in PAYMENT table
    @JsonIgnore
    private OrderEntity order;
}

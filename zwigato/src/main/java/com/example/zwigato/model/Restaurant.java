package com.example.zwigato.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.LifecycleState;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Restaurant {

    @Id
    private int id;

    @Column
    private String name;

    @Column
    private String location;

    @Column
    private boolean isOpen;

    @Column
    @CreationTimestamp
    private Date registerdAt;

//  relationship

    @ManyToMany(mappedBy = "restaurants")
    @JsonIgnore
    private List<MenuItems> menuItems;

}

package com.minimundos.room.reserve.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.management.relation.Role;
import java.util.List;

@Getter
@Setter
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true) //Indicates that the values of that column needs to be unique at the DB.
    private String email;

    private String senha;

    @Enumerated(EnumType.STRING)
    private Role role; //this will be to admin or user

    //Relationship with reserve
    @OneToMany(mappedBy = "user") //Defines the non-dominated side of the bidirectional relationship. ("This relationship is already mapped in another identity, I'm just mirroring here").
    private List<Reserve> reserves;

}

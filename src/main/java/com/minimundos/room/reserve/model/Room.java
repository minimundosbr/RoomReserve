package com.minimundos.room.reserve.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //Long gives us a better usage for biggest numbers

    private String name;

    private Integer maximumCapacity; //Integer is a Wrapper from int, that gives us a better control of it.

    private String local;

    private String benefits;

    //Relationship with reserves
    @OneToMany(mappedBy = "room")
    private List<Reserve> reserves;


}

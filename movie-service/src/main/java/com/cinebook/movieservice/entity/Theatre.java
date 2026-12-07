package com.cinebook.movieservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "theatres")
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String address;

    private Boolean active = true;

    @OneToMany(mappedBy = "theatre")
    private List<Screen> screens = new ArrayList<>();

    public Theatre() {
    }

    // Generate getters and setters using IntelliJ
}
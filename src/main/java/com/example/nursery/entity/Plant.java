package com.example.nursery.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "plants")
public class Plant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category; // Indoor, Outdoor, Anti-Gravity
    private Double price;
    private Integer stock;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String image; // URL or filename
    private boolean featured;
}

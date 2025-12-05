package com.task.property_management_system.properties.models;

import com.task.property_management_system.properties.enums.PropertyType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "properties")
@Getter
@Setter
@NoArgsConstructor
@ToString

public class Property {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String location;

    @Column(nullable = false, unique = false)
    private String city;

    @Column(nullable = false, unique = false)
    private String country;

    @Column(name= "property_type", nullable = false)
    private String propertyType;

    @Column(nullable = false, unique = false)
    private String price;

    @Column(nullable = true, unique = false)
    private String description;

    @Column(nullable = false)
    private String[] images;

    @Column(name = "created_at", nullable = true)
    private LocalDateTime createAt;

    @Column(name = "updated_at",nullable = true)
    private LocalDateTime updatedAt;
}

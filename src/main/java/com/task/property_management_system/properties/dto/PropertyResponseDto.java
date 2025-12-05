package com.task.property_management_system.properties.dto;

import lombok.Data;

@Data
public class PropertyResponseDto {
    private Long id;
    private String name;
    private String location;
    private String city;
    private String country;
    private String price;
    private String propertyType;
    private String description;
    private String[] images;
}

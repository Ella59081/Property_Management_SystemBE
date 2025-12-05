package com.task.property_management_system.properties.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class PropertyRequestDto {
    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "location is required")
    private String location;

    @NotBlank(message = "city is required")
    private String city;

    @NotBlank(message = "country is required")
    private String country;

    @NotBlank(message = "price is required")
    private String price;

    @NotBlank(message = "property type is required")
    private String propertyType;

    private String description;

    @NotEmpty(message = "at least one image is required")
    private String[] images;

}

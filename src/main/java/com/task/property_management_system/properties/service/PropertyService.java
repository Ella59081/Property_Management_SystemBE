package com.task.property_management_system.properties.service;

import com.task.property_management_system.properties.dto.PropertyRequestDto;
import com.task.property_management_system.properties.dto.PropertyResponseDto;

import java.util.List;

public interface PropertyService {
    PropertyResponseDto createProperty(PropertyRequestDto request);
    PropertyResponseDto getPropertyById(Long id);
    List<PropertyResponseDto> getAllProperties();
    PropertyResponseDto updateProperty(Long id, PropertyRequestDto request);
    void deleteProperty(Long id);
}

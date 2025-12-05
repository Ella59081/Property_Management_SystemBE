package com.task.property_management_system.properties.service.impl;
import com.task.property_management_system.properties.dto.PropertyRequestDto;
import com.task.property_management_system.properties.dto.PropertyResponseDto;
import com.task.property_management_system.properties.enums.PropertyType;
import com.task.property_management_system.properties.exceptions.ResourceNotFoundException;
import com.task.property_management_system.properties.mapper.PropertyMapper;
import com.task.property_management_system.properties.models.Property;
import com.task.property_management_system.properties.repository.PropertyRepository;
import com.task.property_management_system.properties.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Transactional

public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository prRepository;
    private final PropertyMapper prMapper;

    @Autowired
    public PropertyServiceImpl( PropertyRepository prRepository,
                                PropertyMapper prMapper) {
        this.prRepository = prRepository;
        this.prMapper = prMapper;
    }

    @Override
    public PropertyResponseDto createProperty(PropertyRequestDto request) {
        Property entity = prMapper.toEntity(request);
        entity.setCreateAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        Property saved = prRepository.save(entity);
        return prMapper.toDto(saved);
    }

    @Override
    public PropertyResponseDto getPropertyById(Long id) {
        Property p = prRepository.findById(id).orElseThrow(() ->
        new ResourceNotFoundException("Property not found with id:" + id));
        return prMapper.toDto(p);
    }

    @Override
    public List<PropertyResponseDto> getAllProperties() {
        return prRepository.findAll().stream().map(prMapper::toDto).toList();
    }

    @Override
    public PropertyResponseDto updateProperty(Long id, PropertyRequestDto request) {
        Property p = prRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Property not found with id:" + id));
        p.setName(request.getName());
        p.setDescription(request.getDescription());
        p.setPrice(request.getPrice());
        p.setLocation(request.getLocation());
        p.setLocation(request.getLocation());
        p.setCity(request.getCity());
        p.setCountry(request.getCountry());
        p.setPropertyType(request.getPropertyType());
        p.setImages(request.getImages());
        p.setUpdatedAt(LocalDateTime.now());
        Property updated = prRepository.save(p);
        return prMapper.toDto(updated);
    }

    @Override
    public void deleteProperty(Long id) {
        if(!prRepository.existsById(id)){
            throw new ResourceNotFoundException("Property not found with id:" + id);
        }
        prRepository.deleteById(id);
    }
}

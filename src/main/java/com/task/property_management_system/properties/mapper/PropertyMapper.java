package com.task.property_management_system.properties.mapper;

import com.task.property_management_system.properties.dto.PropertyRequestDto;
import com.task.property_management_system.properties.dto.PropertyResponseDto;
import com.task.property_management_system.properties.models.Property;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PropertyMapper {
    PropertyMapper INSTANCE = Mappers.getMapper(PropertyMapper.class);
    Property toEntity(PropertyRequestDto toDto);
    PropertyResponseDto toDto (Property entity);
}

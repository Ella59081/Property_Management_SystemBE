package com.task.property_management_system.properties.repository;

import com.task.property_management_system.properties.models.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface PropertyRepository extends JpaRepository <Property, Long> {
    Optional<Property> findByName(String name);
}

package com.task.property_management_system.properties.controller;
import com.task.property_management_system.properties.dto.PropertyRequestDto;
import com.task.property_management_system.properties.dto.PropertyResponseDto;
import com.task.property_management_system.properties.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService prService;

    public PropertyController(PropertyService prService) {
        this.prService = prService;
    }

    @PostMapping
    public ResponseEntity<PropertyResponseDto> createProperty(@Valid @RequestBody
                                                              PropertyRequestDto request){
        PropertyResponseDto response = prService.createProperty(request);
        return ResponseEntity.created(URI.create("/api/properties/" +
                response.getId())).body(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<PropertyResponseDto> getProperty(@PathVariable Long id){
        return ResponseEntity.ok(prService.getPropertyById(id));
    }

    @GetMapping
    public  ResponseEntity<List<PropertyResponseDto>> getAll(){
        return ResponseEntity.ok(prService.getAllProperties());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id){
        prService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<PropertyResponseDto> updateProperty(
            @PathVariable Long id, @Valid @RequestBody PropertyRequestDto request
    ){
        return ResponseEntity.ok(prService.updateProperty(id, request));
    }
}

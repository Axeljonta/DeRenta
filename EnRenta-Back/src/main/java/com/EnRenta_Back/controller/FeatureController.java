package com.EnRenta_Back.controller;

import com.EnRenta_Back.entity.Feature;
import com.EnRenta_Back.service.IFeatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/features")
@RequiredArgsConstructor
public class FeatureController {

    private final IFeatureService featureService;

    // GET Listar todas las características
    @GetMapping
    public ResponseEntity<List<Feature>> getAllFeatures() {
        return ResponseEntity.ok(featureService.getAllFeatures());
    }

    // GET Buscar una característica por ID
    @GetMapping("/{id}")
    public ResponseEntity<Feature> getFeatureById(@PathVariable Long id) {
        return featureService.getFeatureById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST Crear una nueva característica
    @PostMapping
    public ResponseEntity<Feature> createFeature(@Valid @RequestBody Feature feature) {
        Feature createdFeature = featureService.createFeature(feature);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFeature);
    }

    // PUT Actualizar una característica
    @PutMapping("/{id}")
    public ResponseEntity<Feature> updateFeature(@PathVariable Long id, @Valid @RequestBody Feature feature) {
        Feature updatedFeature = featureService.updateFeature(id, feature);
        return ResponseEntity.ok(updatedFeature);
    }

    // DELETE Eliminar una característica
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeature(@PathVariable Long id) {
        featureService.deleteFeature(id);
        return ResponseEntity.noContent().build();
    }
}
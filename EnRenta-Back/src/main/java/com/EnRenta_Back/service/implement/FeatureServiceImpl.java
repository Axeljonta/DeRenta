package com.EnRenta_Back.service.implement;

import com.EnRenta_Back.entity.Feature;
import com.EnRenta_Back.repository.IFeatureRepository;
import com.EnRenta_Back.service.IFeatureService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import com.EnRenta_Back.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FeatureServiceImpl implements IFeatureService {
    private final IFeatureRepository featureRepository;


    @Override
    public List<Feature> getAllFeatures() {
        return featureRepository.findAll();
    }

    @Override
    public Optional<Feature> getFeatureById(Long id) {
        return featureRepository.findById(id);
    }

    @Override
    public Feature createFeature(Feature feature) {
        if (featureRepository.existsByFeatureName(feature.getFeatureName())) {
            throw new IllegalArgumentException("Ya existe una característica con el nombre: " + feature.getFeatureName());
        }
        return featureRepository.save(feature);
    }

    @Override
    public Feature updateFeature(Long id, Feature featureDetails) {
        Feature feature = featureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Característica no encontrada con ID: " + id));

        feature.setFeatureName(featureDetails.getFeatureName());
        feature.setFeatureIcon(featureDetails.getFeatureIcon());

        return featureRepository.save(feature);
    }

    @Override
    public void deleteFeature(Long id) {
        if (!featureRepository.existsById(id)) {
            throw new ResourceNotFoundException("Característica no encontrada con ID: " + id);
        }
        featureRepository.deleteById(id);
    }
}

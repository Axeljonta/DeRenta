package com.EnRenta_Back.service;

import com.EnRenta_Back.entity.Feature;

import java.util.List;
import java.util.Optional;

public interface IFeatureService {
    List<Feature> getAllFeatures();
    Optional<Feature> getFeatureById(Long id);
    Feature createFeature(Feature feature);
    Feature updateFeature(Long id, Feature featureDetails);
    void deleteFeature(Long id);
}

package com.EnRenta_Back.repository;

import com.EnRenta_Back.entity.Feature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IFeatureRepository extends JpaRepository<Feature,Long> {

    boolean existsByFeatureName(String featureName);
    Optional<Feature> findByFeatureName(String featureName);

}

package com.example.nursery.repository;

import com.example.nursery.entity.GardenKit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GardenKitRepository extends JpaRepository<GardenKit, Long> {
    List<GardenKit> findByFeaturedTrue();
}

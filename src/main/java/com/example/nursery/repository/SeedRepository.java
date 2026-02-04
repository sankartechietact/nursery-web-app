package com.example.nursery.repository;

import com.example.nursery.entity.Seed;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeedRepository extends JpaRepository<Seed, Long> {
    List<Seed> findByNameContainingIgnoreCase(String name);

    List<Seed> findByFeaturedTrue();
}

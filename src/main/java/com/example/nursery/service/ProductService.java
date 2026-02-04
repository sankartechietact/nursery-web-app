package com.example.nursery.service;

import com.example.nursery.entity.GardenKit;
import com.example.nursery.entity.Plant;
import com.example.nursery.entity.Seed;
import com.example.nursery.repository.GardenKitRepository;
import com.example.nursery.repository.PlantRepository;
import com.example.nursery.repository.SeedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private PlantRepository plantRepo;
    @Autowired
    private SeedRepository seedRepo;
    @Autowired
    private GardenKitRepository kitRepo;

    // Plants
    public List<Plant> getAllPlants() {
        return plantRepo.findAll();
    }

    public Plant getPlantById(Long id) {
        return plantRepo.findById(id).orElse(null);
    }

    public void savePlant(Plant plant) {
        plantRepo.save(plant);
    }

    public void deletePlant(Long id) {
        plantRepo.deleteById(id);
    }

    public List<Plant> searchPlants(String query) {
        return plantRepo.findByNameContainingIgnoreCase(query);
    }

    public List<Plant> getFeaturedPlants() {
        return plantRepo.findByFeaturedTrue();
    }

    // Seeds
    public List<Seed> getAllSeeds() {
        return seedRepo.findAll();
    }

    public Seed getSeedById(Long id) {
        return seedRepo.findById(id).orElse(null);
    }

    public void saveSeed(Seed seed) {
        seedRepo.save(seed);
    }

    public void deleteSeed(Long id) {
        seedRepo.deleteById(id);
    }

    public List<Seed> searchSeeds(String query) {
        return seedRepo.findByNameContainingIgnoreCase(query);
    }

    public List<Seed> getFeaturedSeeds() {
        return seedRepo.findByFeaturedTrue();
    }

    // Kits
    public List<GardenKit> getAllKits() {
        return kitRepo.findAll();
    }

    public GardenKit getKitById(Long id) {
        return kitRepo.findById(id).orElse(null);
    }

    public void saveKit(GardenKit kit) {
        kitRepo.save(kit);
    }

    public void deleteKit(Long id) {
        kitRepo.deleteById(id);
    }

    public List<GardenKit> getFeaturedKits() {
        return kitRepo.findByFeaturedTrue();
    }
}

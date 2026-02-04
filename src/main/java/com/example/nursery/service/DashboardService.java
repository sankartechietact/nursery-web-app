package com.example.nursery.service;

import com.example.nursery.repository.ContactMessageRepository;
import com.example.nursery.repository.GardenKitRepository;
import com.example.nursery.repository.PlantRepository;
import com.example.nursery.repository.SeedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private PlantRepository plantRepo;
    @Autowired
    private SeedRepository seedRepo;
    @Autowired
    private GardenKitRepository kitRepo;
    @Autowired
    private ContactMessageRepository msgRepo;

    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("plants", plantRepo.count());
        stats.put("seeds", seedRepo.count());
        stats.put("kits", kitRepo.count());
        stats.put("messages", msgRepo.count());
        return stats;
    }
}

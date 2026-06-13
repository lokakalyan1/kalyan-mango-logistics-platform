package com.mango.mangosupplychain.service;

import com.mango.mangosupplychain.entity.Farmer;
import com.mango.mangosupplychain.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FarmerService {

    @Autowired
    private FarmerRepository farmerRepository;

    /**
     * Add a new farmer
     */
    public Farmer addFarmer(Farmer farmer) {
        if (farmerRepository.existsByMobile(farmer.getMobile())) {
            throw new IllegalArgumentException("Farmer with mobile " + farmer.getMobile() + " already exists");
        }
        return farmerRepository.save(farmer);
    }

    /**
     * Get all farmers with pagination
     */
    public Page<Farmer> getAllFarmers(Pageable pageable) {
        return farmerRepository.findAll(pageable);
    }

    /**
     * Get all farmers without pagination
     */
    public List<Farmer> getAllFarmers() {
        return farmerRepository.findAll();
    }

    /**
     * Get farmer by ID
     */
    public Optional<Farmer> getFarmerById(Long farmerId) {
        return farmerRepository.findById(farmerId);
    }

    /**
     * Get farmer by mobile number
     */
    public Optional<Farmer> getFarmerByMobile(String mobile) {
        return farmerRepository.findByMobile(mobile);
    }

    /**
     * Get farmers by name
     */
    public List<Farmer> getFarmersByName(String name) {
        return farmerRepository.findByName(name);
    }

    /**
     * Get farmers by village
     */
    public List<Farmer> getFarmersByVillage(String village) {
        return farmerRepository.findByVillage(village);
    }

    /**
     * Get farmers by variety
     */
    public List<Farmer> getFarmersByVariety(String variety) {
        return farmerRepository.findByVariety(variety);
    }

    /**
     * Search farmers by multiple fields with pagination
     */
    public Page<Farmer> searchFarmers(String keyword, Pageable pageable) {
        return farmerRepository.searchFarmers(keyword, pageable);
    }

    /**
     * Search farmers by name with pagination
     */
    public Page<Farmer> searchFarmersByName(String name, Pageable pageable) {
        return farmerRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    /**
     * Search farmers by village with pagination
     */
    public Page<Farmer> searchFarmersByVillage(String village, Pageable pageable) {
        return farmerRepository.findByVillageContainingIgnoreCase(village, pageable);
    }

    /**
     * Search farmers by variety with pagination
     */
    public Page<Farmer> searchFarmersByVariety(String variety, Pageable pageable) {
        return farmerRepository.findByVarietyContainingIgnoreCase(variety, pageable);
    }

    /**
     * Update farmer details
     */
    public Farmer updateFarmer(Long farmerId, Farmer farmerDetails) {
        Optional<Farmer> existingFarmer = farmerRepository.findById(farmerId);

        if (existingFarmer.isPresent()) {
            Farmer farmer = existingFarmer.get();

            if (farmerDetails.getName() != null && !farmerDetails.getName().isEmpty()) {
                farmer.setName(farmerDetails.getName());
            }
            if (farmerDetails.getMobile() != null && !farmerDetails.getMobile().isEmpty()) {
                farmer.setMobile(farmerDetails.getMobile());
            }
            if (farmerDetails.getVillage() != null && !farmerDetails.getVillage().isEmpty()) {
                farmer.setVillage(farmerDetails.getVillage());
            }
            if (farmerDetails.getVariety() != null && !farmerDetails.getVariety().isEmpty()) {
                farmer.setVariety(farmerDetails.getVariety());
            }

            return farmerRepository.save(farmer);
        } else {
            throw new IllegalArgumentException("Farmer with ID " + farmerId + " not found");
        }
    }

    /**
     * Delete farmer by ID
     */
    public void deleteFarmer(Long farmerId) {
        if (farmerRepository.existsById(farmerId)) {
            farmerRepository.deleteById(farmerId);
        } else {
            throw new IllegalArgumentException("Farmer with ID " + farmerId + " not found");
        }
    }

    /**
     * Check if farmer exists by mobile
     */
    public boolean farmerExistsByMobile(String mobile) {
        return farmerRepository.existsByMobile(mobile);
    }

    /**
     * Get total farmer count
     */
    public long getTotalFarmerCount() {
        return farmerRepository.count();
    }
}

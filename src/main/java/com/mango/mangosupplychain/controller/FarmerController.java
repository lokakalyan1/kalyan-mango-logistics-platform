package com.mango.mangosupplychain.controller;

import com.mango.mangosupplychain.entity.Farmer;
import com.mango.mangosupplychain.service.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/farmers")
@CrossOrigin(origins = "*")
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    /**
     * Add a new farmer
     * POST /api/farmers
     */
    @PostMapping
    public ResponseEntity<Farmer> addFarmer(@RequestBody Farmer farmer) {
        try {
            Farmer newFarmer = farmerService.addFarmer(farmer);
            return new ResponseEntity<>(newFarmer, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Get all farmers with pagination
     * GET /api/farmers?page=0&size=10
     */
    @GetMapping
    public ResponseEntity<Page<Farmer>> getAllFarmers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Farmer> farmers = farmerService.getAllFarmers(pageable);
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Get farmer by ID
     * GET /api/farmers/{farmerId}
     */
    @GetMapping("/{farmerId}")
    public ResponseEntity<Farmer> getFarmerById(@PathVariable Long farmerId) {
        Optional<Farmer> farmer = farmerService.getFarmerById(farmerId);
        return farmer.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));
    }

    /**
     * Get farmer by mobile number
     * GET /api/farmers/mobile/{mobile}
     */
    @GetMapping("/mobile/{mobile}")
    public ResponseEntity<Farmer> getFarmerByMobile(@PathVariable String mobile) {
        Optional<Farmer> farmer = farmerService.getFarmerByMobile(mobile);
        return farmer.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));
    }

    /**
     * Get farmers by name
     * GET /api/farmers/name/{name}
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Farmer>> getFarmersByName(@PathVariable String name) {
        List<Farmer> farmers = farmerService.getFarmersByName(name);
        if (farmers.isEmpty()) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Get farmers by village
     * GET /api/farmers/village/{village}
     */
    @GetMapping("/village/{village}")
    public ResponseEntity<List<Farmer>> getFarmersByVillage(@PathVariable String village) {
        List<Farmer> farmers = farmerService.getFarmersByVillage(village);
        if (farmers.isEmpty()) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Get farmers by variety
     * GET /api/farmers/variety/{variety}
     */
    @GetMapping("/variety/{variety}")
    public ResponseEntity<List<Farmer>> getFarmersByVariety(@PathVariable String variety) {
        List<Farmer> farmers = farmerService.getFarmersByVariety(variety);
        if (farmers.isEmpty()) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Search farmers by keyword with pagination
     * GET /api/farmers/search?keyword=keyword&page=0&size=10
     */
    @GetMapping("/search")
    public ResponseEntity<Page<Farmer>> searchFarmers(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Farmer> farmers = farmerService.searchFarmers(keyword, pageable);
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Search farmers by name with pagination
     * GET /api/farmers/search/name?name=name&page=0&size=10
     */
    @GetMapping("/search/name")
    public ResponseEntity<Page<Farmer>> searchFarmersByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Farmer> farmers = farmerService.searchFarmersByName(name, pageable);
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Search farmers by village with pagination
     * GET /api/farmers/search/village?village=village&page=0&size=10
     */
    @GetMapping("/search/village")
    public ResponseEntity<Page<Farmer>> searchFarmersByVillage(
            @RequestParam String village,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Farmer> farmers = farmerService.searchFarmersByVillage(village, pageable);
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Search farmers by variety with pagination
     * GET /api/farmers/search/variety?variety=variety&page=0&size=10
     */
    @GetMapping("/search/variety")
    public ResponseEntity<Page<Farmer>> searchFarmersByVariety(
            @RequestParam String variety,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Farmer> farmers = farmerService.searchFarmersByVariety(variety, pageable);
        return new ResponseEntity<>(farmers, HttpStatus.OK);
    }

    /**
     * Update farmer details
     * PUT /api/farmers/{farmerId}
     */
    @PutMapping("/{farmerId}")
    public ResponseEntity<Farmer> updateFarmer(
            @PathVariable Long farmerId,
            @RequestBody Farmer farmerDetails) {
        try {
            Farmer updatedFarmer = farmerService.updateFarmer(farmerId, farmerDetails);
            return new ResponseEntity<>(updatedFarmer, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Delete farmer by ID
     * DELETE /api/farmers/{farmerId}
     */
    @DeleteMapping("/{farmerId}")
    public ResponseEntity<String> deleteFarmer(@PathVariable Long farmerId) {
        try {
            farmerService.deleteFarmer(farmerId);
            return new ResponseEntity<>("Farmer deleted successfully", HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Farmer not found", HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Get total farmer count
     * GET /api/farmers/count
     */
    @GetMapping("/count")
    public ResponseEntity<Long> getTotalFarmerCount() {
        long count = farmerService.getTotalFarmerCount();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }
}

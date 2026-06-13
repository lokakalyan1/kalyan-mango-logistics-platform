package com.mango.mangosupplychain.repository;

import com.mango.mangosupplychain.entity.Farmer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {

    // Find farmer by name
    List<Farmer> findByName(String name);

    // Find farmer by mobile
    Optional<Farmer> findByMobile(String mobile);

    // Find farmer by village
    List<Farmer> findByVillage(String village);

    // Find farmer by variety
    List<Farmer> findByVariety(String variety);

    // Search farmers by name with pagination
    Page<Farmer> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Search farmers by village with pagination
    Page<Farmer> findByVillageContainingIgnoreCase(String village, Pageable pageable);

    // Search farmers by variety with pagination
    Page<Farmer> findByVarietyContainingIgnoreCase(String variety, Pageable pageable);

    // Custom query to search farmers by multiple fields
    @Query("SELECT f FROM Farmer f WHERE " +
            "LOWER(f.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(f.village) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(f.variety) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "f.mobile LIKE CONCAT('%', :keyword, '%')")
    Page<Farmer> searchFarmers(@Param("keyword") String keyword, Pageable pageable);

    // Check if farmer exists by mobile
    boolean existsByMobile(String mobile);

    // Get all farmers with pagination
    Page<Farmer> findAll(Pageable pageable);
}

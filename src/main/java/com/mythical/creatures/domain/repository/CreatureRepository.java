package com.mythical.creatures.domain.repository;

import com.mythical.creatures.domain.model.Creature;
import com.mythical.creatures.domain.model.CreatureType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Creature entity
 * Follows Interface Segregation Principle - only necessary methods
 */
@Repository
public interface CreatureRepository extends JpaRepository<Creature, Long> {

    /**
     * Find all creatures by type
     */
    List<Creature> findByType(CreatureType type);

    /**
     * Find all legendary creatures
     */
    List<Creature> findByIsLegendaryTrue();

    /**
     * Find creatures by power level range
     */
    @Query("SELECT c FROM Creature c WHERE c.powerLevel BETWEEN :minPower AND :maxPower ORDER BY c.powerLevel DESC")
    List<Creature> findByPowerLevelRange(@Param("minPower") Integer minPower, @Param("maxPower") Integer maxPower);

    /**
     * Find creatures by origin
     */
    List<Creature> findByOriginContainingIgnoreCase(String origin);

    /**
     * Check if a creature with the given name exists
     */
    boolean existsByNameIgnoreCase(String name);
}

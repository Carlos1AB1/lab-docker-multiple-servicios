package com.mythical.creatures.domain.service;

import com.mythical.creatures.application.dto.CreateCreatureRequest;
import com.mythical.creatures.application.dto.CreatureResponse;
import com.mythical.creatures.application.dto.UpdateCreatureRequest;
import com.mythical.creatures.domain.model.CreatureType;

import java.util.List;

/**
 * Service interface for creature operations
 * Follows Dependency Inversion Principle - depend on abstractions
 */
public interface CreatureService {

    /**
     * Create a new creature
     */
    CreatureResponse createCreature(CreateCreatureRequest request);

    /**
     * Get a creature by ID
     */
    CreatureResponse getCreatureById(Long id);

    /**
     * Get all creatures
     */
    List<CreatureResponse> getAllCreatures();

    /**
     * Update an existing creature
     */
    CreatureResponse updateCreature(Long id, UpdateCreatureRequest request);

    /**
     * Delete a creature by ID
     */
    void deleteCreature(Long id);

    /**
     * Get creatures by type
     */
    List<CreatureResponse> getCreaturesByType(CreatureType type);

    /**
     * Get all legendary creatures
     */
    List<CreatureResponse> getLegendaryCreatures();

    /**
     * Get creatures by power level range
     */
    List<CreatureResponse> getCreaturesByPowerRange(Integer minPower, Integer maxPower);

    /**
     * Search creatures by origin
     */
    List<CreatureResponse> searchCreaturesByOrigin(String origin);
}

package com.mythical.creatures.domain.service.impl;

import com.mythical.creatures.application.dto.CreateCreatureRequest;
import com.mythical.creatures.application.dto.CreatureResponse;
import com.mythical.creatures.application.dto.UpdateCreatureRequest;
import com.mythical.creatures.domain.exception.CreatureAlreadyExistsException;
import com.mythical.creatures.domain.exception.CreatureNotFoundException;
import com.mythical.creatures.domain.model.Creature;
import com.mythical.creatures.domain.model.CreatureType;
import com.mythical.creatures.domain.repository.CreatureRepository;
import com.mythical.creatures.domain.service.CreatureService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of CreatureService
 * Follows Single Responsibility Principle - handles business logic only
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class CreatureServiceImpl implements CreatureService {

    private final CreatureRepository creatureRepository;

    @Override
    @Transactional
    public CreatureResponse createCreature(CreateCreatureRequest request) {
        log.info("Creating new creature with name: {}", request.getName());
        
        // Check if creature already exists
        if (creatureRepository.existsByNameIgnoreCase(request.getName())) {
            throw new CreatureAlreadyExistsException("Creature with name '" + request.getName() + "' already exists");
        }

        Creature creature = Creature.builder()
                .name(request.getName())
                .type(request.getType())
                .origin(request.getOrigin())
                .powerLevel(request.getPowerLevel())
                .description(request.getDescription())
                .isLegendary(request.getIsLegendary())
                .build();

        Creature savedCreature = creatureRepository.save(creature);
        log.info("Creature created successfully with ID: {}", savedCreature.getId());
        
        return CreatureResponse.fromEntity(savedCreature);
    }

    @Override
    public CreatureResponse getCreatureById(Long id) {
        log.info("Fetching creature with ID: {}", id);
        
        Creature creature = creatureRepository.findById(id)
                .orElseThrow(() -> new CreatureNotFoundException("Creature not found with ID: " + id));
        
        return CreatureResponse.fromEntity(creature);
    }

    @Override
    public List<CreatureResponse> getAllCreatures() {
        log.info("Fetching all creatures");
        
        return creatureRepository.findAll().stream()
                .map(CreatureResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CreatureResponse updateCreature(Long id, UpdateCreatureRequest request) {
        log.info("Updating creature with ID: {}", id);
        
        Creature creature = creatureRepository.findById(id)
                .orElseThrow(() -> new CreatureNotFoundException("Creature not found with ID: " + id));

        // Update only provided fields
        if (request.getName() != null) {
            // Check if new name conflicts with existing creature
            if (!creature.getName().equalsIgnoreCase(request.getName()) 
                    && creatureRepository.existsByNameIgnoreCase(request.getName())) {
                throw new CreatureAlreadyExistsException("Creature with name '" + request.getName() + "' already exists");
            }
            creature.setName(request.getName());
        }
        if (request.getType() != null) {
            creature.setType(request.getType());
        }
        if (request.getOrigin() != null) {
            creature.setOrigin(request.getOrigin());
        }
        if (request.getPowerLevel() != null) {
            creature.setPowerLevel(request.getPowerLevel());
        }
        if (request.getDescription() != null) {
            creature.setDescription(request.getDescription());
        }
        if (request.getIsLegendary() != null) {
            creature.setIsLegendary(request.getIsLegendary());
        }

        Creature updatedCreature = creatureRepository.save(creature);
        log.info("Creature updated successfully with ID: {}", updatedCreature.getId());
        
        return CreatureResponse.fromEntity(updatedCreature);
    }

    @Override
    @Transactional
    public void deleteCreature(Long id) {
        log.info("Deleting creature with ID: {}", id);
        
        if (!creatureRepository.existsById(id)) {
            throw new CreatureNotFoundException("Creature not found with ID: " + id);
        }

        creatureRepository.deleteById(id);
        log.info("Creature deleted successfully with ID: {}", id);
    }

    @Override
    public List<CreatureResponse> getCreaturesByType(CreatureType type) {
        log.info("Fetching creatures by type: {}", type);
        
        return creatureRepository.findByType(type).stream()
                .map(CreatureResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<CreatureResponse> getLegendaryCreatures() {
        log.info("Fetching all legendary creatures");
        
        return creatureRepository.findByIsLegendaryTrue().stream()
                .map(CreatureResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<CreatureResponse> getCreaturesByPowerRange(Integer minPower, Integer maxPower) {
        log.info("Fetching creatures with power level between {} and {}", minPower, maxPower);
        
        return creatureRepository.findByPowerLevelRange(minPower, maxPower).stream()
                .map(CreatureResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<CreatureResponse> searchCreaturesByOrigin(String origin) {
        log.info("Searching creatures by origin: {}", origin);
        
        return creatureRepository.findByOriginContainingIgnoreCase(origin).stream()
                .map(CreatureResponse::fromEntity)
                .collect(Collectors.toList());
    }
}

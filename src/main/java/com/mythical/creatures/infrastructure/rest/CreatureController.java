package com.mythical.creatures.infrastructure.rest;

import com.mythical.creatures.application.dto.CreateCreatureRequest;
import com.mythical.creatures.application.dto.CreatureResponse;
import com.mythical.creatures.application.dto.UpdateCreatureRequest;
import com.mythical.creatures.domain.model.CreatureType;
import com.mythical.creatures.domain.service.CreatureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Creature operations
 * Follows REST best practices and proper HTTP status codes
 */
@RestController
@RequestMapping("/api/v1/creatures")
@RequiredArgsConstructor
public class CreatureController {

    private final CreatureService creatureService;

    /**
     * Create a new creature
     * POST /api/v1/creatures
     */
    @PostMapping
    public ResponseEntity<CreatureResponse> createCreature(@Valid @RequestBody CreateCreatureRequest request) {
        CreatureResponse response = creatureService.createCreature(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all creatures
     * GET /api/v1/creatures
     */
    @GetMapping
    public ResponseEntity<List<CreatureResponse>> getAllCreatures() {
        List<CreatureResponse> creatures = creatureService.getAllCreatures();
        return ResponseEntity.ok(creatures);
    }

    /**
     * Get a creature by ID
     * GET /api/v1/creatures/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<CreatureResponse> getCreatureById(@PathVariable Long id) {
        CreatureResponse response = creatureService.getCreatureById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Update a creature
     * PUT /api/v1/creatures/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<CreatureResponse> updateCreature(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCreatureRequest request) {
        CreatureResponse response = creatureService.updateCreature(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a creature
     * DELETE /api/v1/creatures/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCreature(@PathVariable Long id) {
        creatureService.deleteCreature(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get creatures by type
     * GET /api/v1/creatures/type/{type}
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<CreatureResponse>> getCreaturesByType(@PathVariable CreatureType type) {
        List<CreatureResponse> creatures = creatureService.getCreaturesByType(type);
        return ResponseEntity.ok(creatures);
    }

    /**
     * Get all legendary creatures
     * GET /api/v1/creatures/legendary
     */
    @GetMapping("/legendary")
    public ResponseEntity<List<CreatureResponse>> getLegendaryCreatures() {
        List<CreatureResponse> creatures = creatureService.getLegendaryCreatures();
        return ResponseEntity.ok(creatures);
    }

    /**
     * Get creatures by power level range
     * GET /api/v1/creatures/power?min=100&max=5000
     */
    @GetMapping("/power")
    public ResponseEntity<List<CreatureResponse>> getCreaturesByPowerRange(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        List<CreatureResponse> creatures = creatureService.getCreaturesByPowerRange(min, max);
        return ResponseEntity.ok(creatures);
    }

    /**
     * Search creatures by origin
     * GET /api/v1/creatures/search?origin=Greek
     */
    @GetMapping("/search")
    public ResponseEntity<List<CreatureResponse>> searchCreaturesByOrigin(@RequestParam String origin) {
        List<CreatureResponse> creatures = creatureService.searchCreaturesByOrigin(origin);
        return ResponseEntity.ok(creatures);
    }
}

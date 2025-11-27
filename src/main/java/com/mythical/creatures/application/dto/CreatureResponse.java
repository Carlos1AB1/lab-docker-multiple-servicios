package com.mythical.creatures.application.dto;

import com.mythical.creatures.domain.model.Creature;
import com.mythical.creatures.domain.model.CreatureType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for creature responses
 * Follows Open/Closed Principle - stable public API
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatureResponse {

    private Long id;
    private String name;
    private CreatureType type;
    private String origin;
    private Integer powerLevel;
    private String description;
    private Boolean isLegendary;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Factory method to create response from entity
     * Follows Dependency Inversion Principle
     */
    public static CreatureResponse fromEntity(Creature creature) {
        return CreatureResponse.builder()
                .id(creature.getId())
                .name(creature.getName())
                .type(creature.getType())
                .origin(creature.getOrigin())
                .powerLevel(creature.getPowerLevel())
                .description(creature.getDescription())
                .isLegendary(creature.getIsLegendary())
                .createdAt(creature.getCreatedAt())
                .updatedAt(creature.getUpdatedAt())
                .build();
    }
}

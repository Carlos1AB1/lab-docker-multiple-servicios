package com.mythical.creatures.application.dto;

import com.mythical.creatures.domain.model.CreatureType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for creating a new creature
 * Follows Single Responsibility Principle - only for input validation
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCreatureRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotNull(message = "Type is required")
    private CreatureType type;

    @NotBlank(message = "Origin is required")
    @Size(min = 2, max = 100, message = "Origin must be between 2 and 100 characters")
    private String origin;

    @NotNull(message = "Power level is required")
    @Min(value = 1, message = "Power level must be at least 1")
    @Max(value = 10000, message = "Power level cannot exceed 10000")
    private Integer powerLevel;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Legendary status is required")
    private Boolean isLegendary;
}

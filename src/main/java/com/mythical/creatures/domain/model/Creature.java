package com.mythical.creatures.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entity representing a mythical creature
 * Follows JPA best practices and separation of concerns
 */
@Entity
@Table(name = "creatures")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Creature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private CreatureType type;

    @Column(nullable = false, length = 100)
    private String origin;

    @Column(nullable = false)
    private Integer powerLevel;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean isLegendary;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

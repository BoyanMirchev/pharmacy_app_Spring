package com.inf.CSCB869_pharmacy.data.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Medicine extends BaseEntity {

    private String name;

    private int ageAppropriateness; // за каква възраст е лекарството

    private boolean needsRecipe;    // дали трябва рецепта

    // New fields for UI / data
    private String category;

    private BigDecimal price;

}

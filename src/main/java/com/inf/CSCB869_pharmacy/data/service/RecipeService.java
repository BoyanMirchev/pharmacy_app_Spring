package com.inf.CSCB869_pharmacy.data.service;

import com.inf.CSCB869_pharmacy.data.entity.Recipe;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RecipeService {

    List<Recipe> getRecipes();

    Optional<Recipe> getRecipe(Long id);

    Recipe createRecipe(Recipe recipe);

    Recipe updateRecipe(Recipe recipe, Long id);

    void deleteRecipe(Long id);

    List<Recipe> getAllRecipesByCreationDateAndDoctorId(LocalDate creationDate, Long id);

    List<Recipe> getAllRecipesByCreationDateAndDoctorNameContains(LocalDate creationDate, String doctorName);
}
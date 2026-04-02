package com.inf.CSCB869_pharmacy.data.service.impl;

import com.inf.CSCB869_pharmacy.data.entity.Recipe;
import com.inf.CSCB869_pharmacy.data.repo.RecipeRepository;
import com.inf.CSCB869_pharmacy.data.service.RecipeService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeServiceImpl(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public List<Recipe> getRecipes() {
        return this.recipeRepository.findAll();
    }

    @Override
    public Optional<Recipe> getRecipe(Long id) {
        return this.recipeRepository.findById(id);
    }

    @Override
    public Recipe createRecipe(Recipe recipe) {
        return this.recipeRepository.save(recipe);
    }

    @Override
    public Recipe updateRecipe(Recipe recipe, Long id) {
        return this.recipeRepository.findById(id)
                .map(recipeFromDb -> {
                    recipeFromDb.setCreationDate(recipe.getCreationDate());
                    recipeFromDb.setDoctor(recipe.getDoctor());
                    return this.recipeRepository.save(recipeFromDb);
                })
                .orElseGet(() -> this.recipeRepository.save(recipe));
    }

    @Override
    public void deleteRecipe(Long id) {
        this.recipeRepository.deleteById(id);
    }

    @Override
    public List<Recipe> getAllRecipesByCreationDateAndDoctorId(LocalDate creationDate, Long id) {
        return this.recipeRepository.findAllByCreationDateAndDoctorId(creationDate, id);
    }

    @Override
    public List<Recipe> getAllRecipesByCreationDateAndDoctorNameContains(LocalDate creationDate, String doctorName) {
        return this.recipeRepository.findAllByCreationDateAndDoctorNameContains(creationDate, doctorName);
    }
}
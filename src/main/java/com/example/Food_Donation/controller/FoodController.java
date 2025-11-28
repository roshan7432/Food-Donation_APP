package com.example.Food_Donation.controller;

import com.example.Food_Donation.dto.FoodRequestDto;
import com.example.Food_Donation.entity.Food;
import com.example.Food_Donation.repository.FoodRepo;
import com.example.Food_Donation.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FoodController
{
    @Autowired
    private FoodService foodService;

    @PostMapping("/create")
    public ResponseEntity<?> createFood(@RequestBody Long donorId, @Valid @RequestBody FoodRequestDto foodRequestDto)
    {
        Food food = foodService.createFood(donorId, foodRequestDto);
        return ResponseEntity.ok(food);
    }

    @GetMapping("/available")
    public ResponseEntity<List<Food>> listAvailable()
    {
        return  ResponseEntity.ok(foodService.listAvailable());
    }

    @PostMapping("/{id}/pick")
    public ResponseEntity<?> pickFood(@PathVariable Long id)
    {
        Food food = foodService.markPicked(id);
        return ResponseEntity.ok(food);
    }




}

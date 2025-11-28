package com.example.Food_Donation.service;

import com.example.Food_Donation.dto.FoodRequestDto;
import com.example.Food_Donation.entity.Food;
import com.example.Food_Donation.enums.FoodStatus;
import com.example.Food_Donation.repository.FoodRepo;
import com.example.Food_Donation.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService
{
    @Autowired
    private FoodRepo foodRepo;
    @Autowired
    private UserRepo userRepo;

    public Food createFood(Long donorId, FoodRequestDto foodRequestDto)
    {
        Food food = new Food();
        food.setTitle(foodRequestDto.getTitle());
        food.setAddress(foodRequestDto.getAddress());
        food.setStatus(foodRequestDto.getStatus());
        food.setContactNumber(foodRequestDto.getContactNumber());
        food.setQuantity(foodRequestDto.getQuantity());
       return  foodRepo.save(food);
    }
    public List<Food> listAvailable()
    {
        return foodRepo.findByStatus(FoodStatus.AVAILABLE);
    }

    public Food markPicked( Long foodId)
    {
       Food food = foodRepo.findById(foodId).orElse(null);
       food.setStatus(FoodStatus.PICKED);
       return foodRepo.save(food);
    }


}

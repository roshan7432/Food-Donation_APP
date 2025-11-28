package com.example.Food_Donation.repository;

import com.example.Food_Donation.entity.Food;
import com.example.Food_Donation.enums.FoodStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodRepo extends JpaRepository<Food,Long>
{

    List<Food> findByStatus(FoodStatus foodStatus);
}

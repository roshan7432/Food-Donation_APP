package com.example.Food_Donation.controller;

import com.example.Food_Donation.dto.FoodRequestDto;
import com.example.Food_Donation.dto.RegisterDto;
import com.example.Food_Donation.entity.Food;
import com.example.Food_Donation.entity.User;
import com.example.Food_Donation.service.FoodService;
import com.example.Food_Donation.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/food")
public class UserController
{
    @Autowired
    private UserService userService;

   @PostMapping("/registerUser")

    public ResponseEntity<User> registerUser(@RequestBody RegisterDto registerDto)
   {
       User user = userService.register(registerDto);
       user.setPassword(null);
       return  ResponseEntity.ok(user);
   }


}

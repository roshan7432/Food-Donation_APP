package com.example.Food_Donation.repository;

import com.example.Food_Donation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Long>
{

    Optional<User> findByEmail(String email);
}

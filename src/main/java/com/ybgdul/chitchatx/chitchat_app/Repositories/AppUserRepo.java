package com.ybgdul.chitchatx.chitchat_app.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ybgdul.chitchatx.chitchat_app.Entities.AppUser;

public interface AppUserRepo extends JpaRepository<AppUser, Long>{
    
    public Optional<AppUser> findByUsername(String username);
}

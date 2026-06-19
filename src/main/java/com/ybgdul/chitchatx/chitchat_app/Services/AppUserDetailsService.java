package com.ybgdul.chitchatx.chitchat_app.Services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ybgdul.chitchatx.chitchat_app.Entities.AppUser;
import com.ybgdul.chitchatx.chitchat_app.Repositories.AppUserRepo;

@Service
public class AppUserDetailsService implements UserDetailsService{
    
    private final AppUserRepo userRepo;

    public AppUserDetailsService(AppUserRepo userRepo) { 
        this.userRepo = userRepo;
    }

    @Override 
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{ 
        AppUser user = userRepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        return new CustomUserDetails(user);
    }

}

package com.ybgdul.chitchatx.chitchat_app.Services;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.ybgdul.chitchatx.chitchat_app.Entities.AppUser;

public class CustomUserDetails implements UserDetails{

    private final AppUser appUser;

    public CustomUserDetails(AppUser appUser) {
        this.appUser = appUser;
    }

    public AppUser getUser() {
        return appUser;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
       return List.of( 
        new SimpleGrantedAuthority("ROLE_" + appUser.getRole())
       );
    }

    @Override
    public @Nullable String getPassword() {
        return appUser.getHashedPassword();
    }

    @Override
    public String getUsername() {
       return appUser.getUsername();
    }
    
}

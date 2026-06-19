package com.ybgdul.chitchatx.chitchat_app.Services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ybgdul.chitchatx.chitchat_app.Entities.AppUser;
import com.ybgdul.chitchatx.chitchat_app.Repositories.AppUserRepo;
import com.ybgdul.chitchatx.chitchat_app.Utilities.DTOs.RegisterDto;
import com.ybgdul.chitchatx.chitchat_app.Utilities.Enums.UserRoleEnum;

@Service
public class AppUserService {

    private final AppUserRepo userRepo;
    private final PasswordEncoder encoder;

    public AppUserService( AppUserRepo userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @Transactional
    @SuppressWarnings("CallToPrintStackTrace")
    public void register(RegisterDto body) { 
        try {
        AppUser user = new AppUser();
        user.setEmail(body.email());
        user.setUsername(body.username());
        user.setHashedPassword(encoder.encode(body.password()));
        user.setRole(UserRoleEnum.USER);

        userRepo.saveAndFlush(user);
        } catch(Exception e) { 
            e.printStackTrace();
        }
    }

    public AppUser save(AppUser user) {
        return userRepo.saveAndFlush(user);
    }

    public AppUser update(AppUser user) { 
        return userRepo.save(user);
    }

    public AppUser find(String username) { 
        return userRepo.findByUsername(username).orElseThrow(() -> new NullPointerException("User by that Username Doesn't Exist"));
    }

    public AppUser find(Long id) { 
        return userRepo.findById(id).orElseThrow(() -> new NullPointerException("User by that ID Doesn't Exist"));
    }
}

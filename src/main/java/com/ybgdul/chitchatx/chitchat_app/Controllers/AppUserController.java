package com.ybgdul.chitchatx.chitchat_app.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ybgdul.chitchatx.chitchat_app.Services.AppUserService;
import com.ybgdul.chitchatx.chitchat_app.Utilities.DTOs.RegisterDto;

@RestController
@RequestMapping("/users")
public class AppUserController {

    private final AppUserService userService;
    private final AuthenticationManager manager;

    public AppUserController(AppUserService userService, AuthenticationManager manager) { 
        this.userService = userService;
        this.manager= manager;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody RegisterDto body) {

        userService.register(body);

        Authentication auth = manager.authenticate(new UsernamePasswordAuthenticationToken(body.username(), body.password()));

        SecurityContextHolder.getContext().setAuthentication(auth);

        return ResponseEntity.ok().build();
    }
}

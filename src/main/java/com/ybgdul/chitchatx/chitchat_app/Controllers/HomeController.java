package com.ybgdul.chitchatx.chitchat_app.Controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "what's popping";
    }
    
}

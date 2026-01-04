package com.weather.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String home() {
        return "register";
    }
    
    @GetMapping("/register")
    public String register() {
        return "register";
    }
    
    @GetMapping("/loading")
    public String loading() {
        return "loading";
    }
    
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
    
    @GetMapping("/radar")
    public String radar() {
        return "radar";
    }
    
    @GetMapping("/extended-forecast")
    public String extendedForecast() {
        return "extended-forecast";
    }
    
    @GetMapping("/specialized")
    public String specialized() {
        return "specialized";
    }
    
    @GetMapping("/settings")
    public String settings() {
        return "settings";
    }
}

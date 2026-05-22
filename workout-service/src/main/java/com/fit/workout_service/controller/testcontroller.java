package com.fit.workout_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/workout")
public class testcontroller {
     @GetMapping("/test")
    public String test() {
        return "Workout OK";
    }
    
}

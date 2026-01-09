package com.example.demo.controllers;

import com.example.demo.entity.Players;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlayerController {

    @PostMapping("/player")
    public String Players(){
        return "hello players";
    }
}

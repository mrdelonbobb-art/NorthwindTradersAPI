package com.pluralsight.NorthwindTradersAPI.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    //if no country is typed it will default to hello world

    public String helloWorld(@RequestParam(defaultValue = "world")String country){
        return "Hello"+ " " + country;
        //http://localhost:8080/?country=guyana

    }
}

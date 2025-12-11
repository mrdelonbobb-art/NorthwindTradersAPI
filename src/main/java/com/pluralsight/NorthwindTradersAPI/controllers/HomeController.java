package com.pluralsight.NorthwindTradersAPI.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//import static jdk.internal.org.jline.reader.impl.LineReaderImpl.CompletionType.List;

@RestController
public class HomeController {
    @GetMapping("/")
    //if no country is typed it will default to hello world

    public String helloWorld(@RequestParam(defaultValue = "world")String country){
        return "Hello"+ " " + country;
        //http://localhost:8080/?country=guyana

    }
    public String products(@RequestParam(defaultValue = "products")String products){
        return products;
    }
    public String category(@RequestParam(defaultValue = "categories")String category){
        return category;
    }
}

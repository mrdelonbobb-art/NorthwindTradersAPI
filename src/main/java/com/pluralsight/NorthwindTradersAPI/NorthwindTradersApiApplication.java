package com.pluralsight.NorthwindTradersAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NorthwindTradersApiApplication {
    public static void main(String[] args) {

        //makes username and password provided run for the database
        if (args.length != 2) {
            System.out.println("Usage: java -jar app.jar <username> <password>");
            System.exit(1);
        }

        // Set system properties with the username and password for Spring to read
        System.setProperty("dbUsername", args[0]);
        System.setProperty("dbPassword", args[1]);

        SpringApplication.run(NorthwindTradersApiApplication.class, args);
    }

}

package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;


// Starts the Spring Boot application
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

// Handles HTTP requests
@Controller
class PageController {

    // Home page: http://localhost:8080/
    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "Hello World!";
    }
}

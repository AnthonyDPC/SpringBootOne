
package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

// Handles HTTP requests
@Controller
public class PageController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "Hello World!";
    }

    @GetMapping("/about")
    @ResponseBody
    public String about() {
        return "About Me - I'm learning Spring Boot!";
    }

    @GetMapping("/contact")
    @ResponseBody
    public String contact() {
        return "Contact Me!";
    }
}

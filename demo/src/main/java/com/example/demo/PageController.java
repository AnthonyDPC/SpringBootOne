package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

	@GetMapping("/")
	public String home() {
		return "forward:/index.html";
	}

	@GetMapping("/about")
	public String about() {
		return "forward:/about.html";
	}

	@GetMapping("/contact-me")
	public String contactMe() {
		return "forward:/contact-me.html";
	}

}
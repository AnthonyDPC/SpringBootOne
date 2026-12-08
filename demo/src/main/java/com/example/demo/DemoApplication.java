// In Node.js: there's no real equivalent. A Java "package" is like the folder
// path of a module. This file lives in src/main/java/com/example/demo/, so its
// package is "com.example.demo". In Node, the file's location alone defines the
// module; in Java you must also declare it at the top of the file.
package com.example.demo;

// In Node.js:
// import { SpringApplication } from 'springframework/boot';)
// Pulls in the class that knows how to start the whole app, similar to
// pulling in express with require('express').
import org.springframework.boot.SpringApplication;

// In Node.js: another import. This one brings in an "annotation"
// (the @Something you see below), which Node doesn't really have.
import org.springframework.boot.autoconfigure.SpringBootApplication;

// In Node.js: const express = require('express');
// Imports the @Controller annotation used by PageController below.
import org.springframework.stereotype.Controller;

// In Node.js: nothing extra to import. In Express, .get() is a method on the
// router. In Spring, @GetMapping is a separate annotation you import.
import org.springframework.web.bind.annotation.GetMapping;

// In Node.js: this one line replaces a lot of setup you'd write by hand:
//   const express = require('express');
//   const app = express();
//   app.use(express.static('public'));          // serve static files
//   app.use('/', require('./PageController'));  // register your routes
// "@SpringBootApplication" tells Spring: "scan this package (and sub-packages)
// for controllers/services and wire everything up automatically."
// That's why you never import PageController here: Spring finds it by itself.
@SpringBootApplication
// In Node.js: roughly like the index.js file itself.
// In Java, all code has to live inside a class, even the entry point.
public class DemoApplication {

	// In Node.js: there's no "main" function. Node just runs server.js from top
	// to bottom when you type `node server.js`. In Java, the JVM looks for this
	// exact method signature as the starting point.
	//   - public: can be called from outside (the JVM needs to call it)
	//   - static: belongs to the class, so no `new DemoApplication()` is needed
	//   - void:   returns nothing
	//   - String[] args: command-line arguments, like process.argv in Node
	public static void main(String[] args) {
		// In Node.js: app.listen(8080, () => console.log('Server running'));
		// Starts the embedded web server (Tomcat) on port 8080 by default.
		SpringApplication.run(DemoApplication.class, args);
	} // end of main(): in Node, the end of server.js

}

// ---------------------------------------------------------------------------
// PageController (moved here from PageController.java, just for learning)
// ---------------------------------------------------------------------------
// In Node.js: like writing your routes directly in server.js instead of
// keeping them in a separate routes/pages.js file. Small Express apps often do this.
//
// Java rule: a file can hold many classes, but only ONE can be "public", and it
// must match the file name (DemoApplication). So this class has no "public".
// Spring still finds it, because it's in the same package (com.example.demo).

// In Node.js: const router = express.Router();
// "@Controller" marks this class as a group of routes. Spring finds it
// automatically (thanks to @SpringBootApplication) and registers it.
// In Express you would also need: app.use('/', router); in your server.js.
@Controller
// In Node.js: the block of route definitions.
// Each method inside the class is one route handler.
class PageController {

	// In Node.js: router.get('/', (req, res) => { ... });
	// "@GetMapping("/")" says: when a GET request comes in for "/", run the
	// method right below.
	@GetMapping("/")
	// In Node.js: the handler function (req, res) => { ... }
	// "String" is the return type: this method returns text, and Spring reads
	// that text as an instruction for what to send back.
	// (You can add req/res-like parameters if you need them, but here we don't.)
	public String home() {
		// In Node.js: res.sendFile(path.join(__dirname, 'public', 'index.html'));
		// "forward:" tells Spring to hand the request over internally to
		// /index.html, which Spring serves from src/main/resources/static/
		// (like the "public" folder used with express.static('public')).
		// The browser's URL stays "/"; it is not a redirect.
		return "forward:/index.html";
	} // end of the handler, like the closing }); in Express

	// In Node.js: router.get('/about', (req, res) => { ... });
	@GetMapping("/about")
	public String about() {
		// In Node.js: res.sendFile(path.join(__dirname, 'public', 'about.html'));
		return "forward:/about.html";
	}

	// In Node.js: router.get('/contact-me', (req, res) => { ... });
	@GetMapping("/contact-me")
	// Java method names can't contain "-", so the method is "contactMe".
	// The URL comes from the @GetMapping text, not from the method name.
	public String contactMe() {
		// In Node.js: res.sendFile(path.join(__dirname, 'public', 'contact-me.html'));
		return "forward:/contact-me.html";
	}

	// In Node.js: no module.exports needed. The routes live in the same file
	// as the app, and Spring finds this class on its own because of @Controller.
} // end of the class

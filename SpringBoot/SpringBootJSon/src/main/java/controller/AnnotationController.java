package controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import model.User;
import model.UserRequest;

@RestController
public class AnnotationController {
	
	 @GetMapping("/hello")
	 public String hello() {
	     return "Hello from Spring Boot GetMapping in Postman !";
	 }
	
	@PostMapping("/register")
     public Map<String, String> greetUser(@RequestBody User request) {
        String name = request.getName();
        String email=request.getEmail();
        String message = "Welcome, " + name +" Your Mail Id is:" +email+"!!!";

        Map<String, String> response = new HashMap<>();
        response.put("message", message);
      return response;
	}
	

	@PostMapping("/greet")
	 public Map<String, String> greetUser(@RequestBody UserRequest request) {
		String name = request.getName(); 
        int age = request.getAge();  
        String message = "Hello, " + name + "! You are " + age + " years old.";
 
        Map<String, String> response = new HashMap<>();
        response.put("message", message);
      return response;
    }
}
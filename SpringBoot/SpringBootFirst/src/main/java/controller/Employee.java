package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Employee {
	@GetMapping("/employee/{id}/{name}")
	
	public String Employee(@PathVariable int id,@PathVariable String name) {
		return "Employee ID: " +id+", Employee Name: "+name;
	}
}

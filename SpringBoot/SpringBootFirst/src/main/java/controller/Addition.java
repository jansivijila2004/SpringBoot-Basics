package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Addition {
	
	@GetMapping("/add")
	
	public static String add(@RequestParam int a,@RequestParam int b) {
		return "Sum is "+(a+b);
	}
}

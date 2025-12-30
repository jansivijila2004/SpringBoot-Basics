package controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import model.Product;

@RestController
public class Order {
	@PostMapping("/product")
	public  Map<String,String> greetUser(@RequestBody Product request){
		int quantity=request.getQuantity();
		String product=request.getProduct();
		String message="Order placed for "+quantity+" "+product+"(s)";
		
		Map<String, String> response = new HashMap<>();;
		response.put("Message",message);
	return response;
	}
}

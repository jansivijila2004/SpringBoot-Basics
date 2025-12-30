package controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import model.Feed;

@RestController
public class FeedBack {
	@PostMapping("/feedback")
	public  Map<String,String> greetUser(@RequestBody Feed request){
		int rating=request.getRating();
		String comment=request.getComment();
		String message="Rating : "+rating+", Comment : "+comment;
		
		Map<String, String> response = new HashMap<>();;
		response.put("Result",message);
	return response;
	}
}

package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class OddEven {

    @GetMapping("/check")
    public String check(@RequestParam int number) {
        if (number % 2 == 0) {
            return number + " is an Even number";
        } else {
            return number + " is an Odd number";
        }
    }
}

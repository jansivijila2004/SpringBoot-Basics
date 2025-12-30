package controller;

import java.time.Year;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Age {

    @GetMapping("/age/{name}/{birthYear}")
    public String calculateAge(@PathVariable String name,
                               @PathVariable int birthYear) {

        int currentYear = Year.now().getValue();
        int age = currentYear - birthYear;

        return "Hello " + name + ", Your age is " + age + " years.";
    }
}

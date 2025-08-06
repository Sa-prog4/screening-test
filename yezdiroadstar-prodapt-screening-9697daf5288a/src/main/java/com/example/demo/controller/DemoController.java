package com.example.demo.controller;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController  //marks this class as a request handler for RESTful web services.
@RequestMapping // to map web requests to specific handler
public class DemoController {
	
	@GetMapping("/remove")  //maps HTTP GET requests for the "/remove" endpoint to this method.
    public ResponseEntity<String> removeFirstAndLastChars //a method that handles the request and returns a ResponseEntity containing a String 
	(@RequestParam(required = true, name = "inputString") String inputString) 
	{
        if (StringUtils.length(inputString) < 2) { //Checks if the length of the input string is less than 2.
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("inputString must be atleast 2 chracters long"); // If yes, returning a 400 Bad Request HTTP response with error message
        }

        if (StringUtils.length(inputString) == 2) { // Checks if the length of the input string is exactly 2
            return ResponseEntity.ok(""); // If yes, returning a 200 OK response with an empty string as the body.
        }
	// If the inputString has more than 2 characters, returning a 200 OK response.
        // The body contains the substring from the second character to the second-to-last character
        return ResponseEntity.ok(inputString.substring(1, inputString.length() - 1));
    }
}

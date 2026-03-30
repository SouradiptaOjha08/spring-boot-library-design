package com.greatlearning.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greatlearning.library.model.GreatLearning;
import com.greatlearning.library.service.ExampleService;

import io.swagger.v3.oas.annotations.Operation;

//@Controller
@RestController
public class ExampleController {
	
	@Autowired
	ExampleService exampleService;
	
	@Operation(summary = "Provides information about this course")
	@GetMapping("/info")
	// @ResponseBody
	public GreatLearning get() {
		return exampleService.get();
	}
	
	@Operation(summary = "Allows you to customize information about a course")
	@PostMapping("/customInfo")
	public GreatLearning customInfo(String courseName, String courseType, String firstName, String lastname) {
		return exampleService.customInfo(courseName, courseType, firstName, lastname );
	}

}

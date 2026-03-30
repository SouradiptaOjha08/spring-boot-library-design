package com.greatlearning.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greatlearning.library.service.LibraryCountService;
import com.greatlearning.library.serviceImpl.LibraryCountServiceImpl;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/countService")
public class LibraryCountController {
	
	@Autowired
	LibraryCountService countService;
	
	@Operation(summary = "Count Libraries", description = "Counts the number of libraries in the library table")
	@GetMapping("/countLibraries")
	public long countLibraries() {
		return countService.countLibraries();
	}
	
	@Operation(summary = "Count Libraries with No books", description = "Counts the number of libraries in the library table which has no books in it")
	@GetMapping("/countLibrariesWithZeroBooks")
	public long countLibrariesWithZeroBooks() {
		return countService.countLibrariesWithZeroBooks();
	}
	
	
}

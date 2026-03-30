package com.greatlearning.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greatlearning.library.entity.Library;
import com.greatlearning.library.service.LibraryCreateService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/createService")
public class LibraryCreateController {

	@Autowired
	LibraryCreateService createService;
		
	@Operation(summary = "Add Single Library", description = "This API allows you to add a single library to Library table")
	@PostMapping("/addSingleLibrary")
	public String addSingleLibrary(Library library) {
		return createService.addSingleLibrary(library);
	}
	
	@Operation(summary = "Add Multiple Libraries", description = "This API allows you to add multiple libraries to Library table")
	@PostMapping("/insertAllLibraries")
	public String insertAllLibraries(@RequestBody List<Library> libraries) {
		return createService.addAllLibraries(libraries);
	}
		
	@Operation(summary = "Add Single Library", description = "This API allows you to add single library to Library table and it internally uses a combined method of save and flush")
	@PostMapping("/addLibrararywithSaveAndFlush")
	public Library addLibrararywithSaveAndFlush(Library library) {
		return createService.addLibrararywithSaveAndFlush(library);
	}
	
	
}




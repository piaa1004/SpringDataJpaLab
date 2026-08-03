package com.ysy.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ysy.demo.dto.PersonDTO;
import com.ysy.demo.dto.UserDTO;
import com.ysy.demo.entity.Person;
import com.ysy.demo.service.PersonService;

@RestController
@RequestMapping("/persons")
public class PersonController {
	
	@Autowired
	private PersonService personService;
	
	
	@GetMapping
	public ResponseEntity<List<PersonDTO>> getPersons(@RequestParam String name) {
		return ResponseEntity.ok(personService.findByDepartmentName(name));
	}

}

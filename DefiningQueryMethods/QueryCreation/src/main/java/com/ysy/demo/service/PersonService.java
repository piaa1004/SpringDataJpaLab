package com.ysy.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ysy.demo.dto.PersonDTO;
import com.ysy.demo.dto.UserDTO;
import com.ysy.demo.entity.Person;
import com.ysy.demo.entity.User;
import com.ysy.demo.repository.PersonRepository;

@Service
public class PersonService {
	
	@Autowired
	private PersonRepository personRepository;
	
	public List<PersonDTO> findByDepartmentName(String name) {
		
		List<Person> persons = personRepository.findByDepartmentName(name);
	    
        return persons.stream()
                    .map(PersonDTO::fromEntity) // 
                    .collect(Collectors.toList());
	}

}

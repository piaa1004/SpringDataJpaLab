package com.ysy.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ysy.demo.dto.PersonDTO;
import com.ysy.demo.h2.entity.Person;
import com.ysy.demo.h2.repository.PersonRepository;



@Service
public class PersonService {
	
	private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public long countByLastname(String lastname) {
        return personRepository.countByLastname(lastname);
    }
   

    @Transactional(transactionManager="h2TransactionManager")
    public PersonDTO savePerson(Person person) {
    	Person savedPerson = personRepository.save(person);
        return PersonDTO.fromEntity(savedPerson); 
    }

    public List<PersonDTO> findAll() {
        List<Person> users = (List<Person>) personRepository.findAll();
        return users.stream()
                    .map(PersonDTO::fromEntity) // User -> UserDTO 변환
                    .collect(Collectors.toList());
    }

    public PersonDTO findById(Long id) {
        Person person = personRepository.findById(id).orElse(null);
        return PersonDTO.fromEntity(person); // User -> UserDTO 변환 (null 가능성 처리)
    }


    @Transactional(transactionManager="h2TransactionManager")
    public void updatePerson(String firstname, String lastname) {
    	List<Person> persons = personRepository.findByLastname(lastname);
        
        
    }
	

}

package com.ysy;

import java.util.Arrays;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ysy.demo.h2.entity.Person;
import com.ysy.demo.h2.repository.PersonRepository;
import com.ysy.demo.mysql.entity.User;
import com.ysy.demo.mysql.repository.UserRepository;


@SpringBootApplication
public class ConfigurationApplication {
	
	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(ConfigurationApplication.class, args);
	}
	
	@Bean
	public CommandLineRunner runner(PersonRepository repository) {
		
		return args -> {
			Person person = new Person();
			person.setFirstname("sungwon");
			person.setLastname("seo");

			repository.save(person);
			Person saved = repository.
					findById(person.getId()).
					orElseThrow(NoSuchElementException::new);
	    };
	}
	
	@Bean
    public CommandLineRunner commandLineRunner() {
        return args -> {
            // User 객체를 생성하여 데이터베이스에 저장
            User user1 = new User();
            user1.setFirstname("kris");
            user1.setLastname("jonson");
            user1.setEmail("swseokitec@example.com");

            User user2 = new User();
            user2.setFirstname("Jane");
            user2.setLastname("Doe");
            user2.setEmail("ysy0305@example.com");

            // User 객체를 데이터베이스에 삽입
            userRepository.saveAll(Arrays.asList(user1, user2));
            System.out.println("Users have been inserted.");
        };
    }

}

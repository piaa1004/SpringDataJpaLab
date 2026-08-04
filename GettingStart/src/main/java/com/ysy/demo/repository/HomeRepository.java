package com.ysy.demo.repository;

import java.util.Optional;

import org.springframework.data.repository.Repository;

import com.ysy.demo.entity.Home;

public interface HomeRepository extends Repository<Home, Long> {
	
	Home save(Home home);

	// find...By : Subject
	// Id : Predicate
    Optional<Home> findById(long id);

}

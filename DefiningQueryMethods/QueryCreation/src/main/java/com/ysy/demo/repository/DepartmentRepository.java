package com.ysy.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ysy.demo.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}

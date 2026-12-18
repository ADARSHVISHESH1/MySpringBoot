package com.example.MySpringBoot;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
	List<Employee> findByName(String name);
}
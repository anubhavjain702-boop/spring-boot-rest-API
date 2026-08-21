package com.anubhav.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anubhav.restapi.entity.Student;

public interface studentrepository extends JpaRepository<Student, Integer>{

}

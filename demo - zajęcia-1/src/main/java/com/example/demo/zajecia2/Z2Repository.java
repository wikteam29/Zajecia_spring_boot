package com.example.demo.zajecia2;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//@Repository
public interface Z2Repository extends JpaRepository<Z2, Long> {
    List<Z2> findByName(String name);
}

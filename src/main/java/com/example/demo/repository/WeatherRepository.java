package com.example.demo.repository;

import com.example.demo.model.WeatherData;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherData, Long> {
    // Optional<Policy> findByPolicyNumber(String policyNumber);
}
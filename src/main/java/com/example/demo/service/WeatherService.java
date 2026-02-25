package com.example.demo.service;

import com.example.demo.model.WeatherData;
import com.example.demo.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {
    @Autowired
    private WeatherRepository weatherRepository;

    public List<WeatherData> getAllWeatherData() {
        return weatherRepository.findAll();
    }

    public Optional<WeatherData> getWeatherDataById(Long id) {
        return weatherRepository.findById(id);
    }
}

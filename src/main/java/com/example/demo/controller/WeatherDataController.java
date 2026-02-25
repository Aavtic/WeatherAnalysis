package com.example.demo.controller;

import com.example.demo.model.WeatherData;
import com.example.demo.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weather_info")
@CrossOrigin(origins = "http://localhost:3000")
public class WeatherDataController {
    @Autowired
    private WeatherService weatherService;

    @GetMapping
    public ResponseEntity<List<WeatherData>> getWeatherData() {
        return ResponseEntity.ok(weatherService.getAllWeatherData());
    }
}

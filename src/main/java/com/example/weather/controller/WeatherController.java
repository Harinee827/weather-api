package com.example.weather.controller;

import com.example.weather.model.WeatherRecord;
import com.example.weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class WeatherController {
    @Autowired
    private WeatherService service;

    @GetMapping("/weather")
    public List<WeatherRecord> getWeather(
            @RequestParam(required = false) String date,
            @RequestParam(required = false) Integer month) {
        if (date != null) {
            return service.getByDate(LocalDate.parse(date));
        }
        if (month != null) {
            return service.getByMonth(month);
        }
        throw new IllegalArgumentException("Provide date or month");
    }

    @GetMapping("/stats/{year}")
    public Map<String, List<Double>> getStats(@PathVariable int year) {
        return service.getMonthlyStats(year);
    }
}

package com.example.weather.service;

import com.example.weather.model.WeatherRecord;
import com.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository repo;

    public List<WeatherRecord> getByDate(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(LocalTime.MAX);
        return repo.findByTimestampBetween(start, end);
    }

    public List<WeatherRecord> getByMonth(int month) {
        LocalDate startDate = LocalDate.of(2005, month, 1);
        LocalDate endDate = LocalDate.of(2024, month, startDate.lengthOfMonth());
        return repo.findByTimestampBetween(startDate.atStartOfDay(), endDate.atTime(LocalTime.MAX));
    }

    public Map<String, List<Double>> getMonthlyStats(int year) {
        Map<String, List<Double>> stats = new LinkedHashMap<>();
        for (int m = 1; m <= 12; m++) {
            LocalDate startDate = LocalDate.of(year, m, 1);
            LocalDate endDate = LocalDate.of(year, m, startDate.lengthOfMonth());
            List<Double> temps = repo.findByTimestampBetween(
                    startDate.atStartOfDay(),
                    endDate.atTime(LocalTime.MAX))
                .stream()
                .map(WeatherRecord::getTemperature)
                .sorted()
                .collect(Collectors.toList());

            if (temps.isEmpty()) {
                stats.put("month" + m, List.of());
            } else {
                double min = temps.get(0);
                double max = temps.get(temps.size() - 1);
                double median = temps.size() % 2 == 1
                        ? temps.get(temps.size() / 2)
                        : (temps.get(temps.size() / 2 - 1) + temps.get(temps.size() / 2)) / 2.0;
                stats.put("month" + m, List.of(min, median, max));
            }
        }
        return stats;
    }
}

package com.example.weather.repository;

import com.example.weather.model.WeatherRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface WeatherRepository extends JpaRepository<WeatherRecord, Long> {
    List<WeatherRecord> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
}

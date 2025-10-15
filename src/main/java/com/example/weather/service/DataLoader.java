package com.example.weather.service;

import com.example.weather.model.WeatherRecord;
import com.example.weather.repository.WeatherRepository;
import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class DataLoader {

    @Autowired
    private WeatherRepository repository;

    private static final DateTimeFormatter CSV_TS_FORMAT =
        DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

    @PostConstruct
    public void loadCsv() {
        try (var is = getClass()
                .getClassLoader()
                .getResourceAsStream("testset.csv")) {

            if (is == null) {
                throw new FileNotFoundException("testset.csv not found");
            }

            try (CSVReader reader = new CSVReader(new InputStreamReader(is))) {
                reader.readNext();  // skip header
                String[] line;
                while ((line = reader.readNext()) != null) {
                    var rec = new WeatherRecord();

                    // Full timestamp
                    String raw = line[0];  
                    LocalDateTime ts = LocalDateTime.parse(raw, CSV_TS_FORMAT);
                    rec.setTimestamp(ts);

                    rec.setCondition(line[1]);
                    rec.setHeatIndex(parseDoubleOrZero(line[5]));
                    rec.setHumidity(parseDoubleOrZero(line[6]));
                    rec.setPressure(parseDoubleOrZero(line[8]));
                    rec.setTemperature(parseDoubleOrZero(line[11]));

                    repository.save(rec);
                }
            }

            System.out.println("✔ Loaded records: " + repository.count());
        } catch (Exception e) {
            e.printStackTrace();
            throw new IllegalStateException("Failed to load CSV", e);
        }
    }

    private double parseDoubleOrZero(String s) {
        if (s == null) return 0.0;
        String t = s.trim();
        if (t.isEmpty() || t.equalsIgnoreCase("N/A") || t.equals("-9999")) {
            return 0.0;
        }
        return Double.parseDouble(t);
    }
}

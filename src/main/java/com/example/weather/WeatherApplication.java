package com.example.weather;

import com.example.weather.model.Location;
import com.example.weather.model.Meteo;
import com.example.weather.repository.LocationRepository;
import com.example.weather.repository.MeteoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class WeatherApplication {

    public static void main(String[] args) {
        SpringApplication.run(WeatherApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(LocationRepository locationRepository,
                               MeteoRepository meteoRepository) {
        return args -> {
            Location warsaw = new Location("Poland", "Warsaw");
            Location berlin = new Location("Germany", "Berlin");

            locationRepository.save(warsaw);
            locationRepository.save(berlin);

            meteoRepository.save(new Meteo(LocalDate.now().minusDays(1), 10.5, warsaw));
            meteoRepository.save(new Meteo(LocalDate.now(), 12.3, warsaw));
            meteoRepository.save(new Meteo(LocalDate.now(), 8.7, berlin));
        };
    }
}

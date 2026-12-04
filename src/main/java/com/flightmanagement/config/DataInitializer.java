package com.flightmanagement.config;

import com.flightmanagement.model.Flight;
import com.flightmanagement.model.User;
import com.flightmanagement.model.enums.FlightStatus;
import com.flightmanagement.model.enums.Role;
import com.flightmanagement.repository.FlightRespository;
import com.flightmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            UserRepository userRepository,
            FlightRespository flightRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            // Seed Admin User
            if (!userRepository.existsByEmail("admin@airline.com")) {
                User admin = new User();
                admin.setName("Flight Controller Admin");
                admin.setEmail("admin@airline.com");
                admin.setPassword(passwordEncoder.encode("password123"));
                admin.setRole(Role.ROLE_ADMIN);
                userRepository.save(admin);
            }

            // Seed Passenger User
            if (!userRepository.existsByEmail("passenger@example.com")) {
                User passenger = new User();
                passenger.setName("Mantu Mehta");
                passenger.setEmail("passenger@example.com");
                passenger.setPassword(passwordEncoder.encode("password123"));
                passenger.setRole(Role.ROLE_USER);
                userRepository.save(passenger);
            }

            // Seed Flights
            if (flightRepository.count() == 0) {
                Flight f1 = Flight.builder()
                        .flightNumber("AI-202")
                        .flightName("Air India Express")
                        .source("DEL")
                        .destination("BOM")
                        .flightDate(LocalDate.now().plusDays(2))
                        .departureTime(LocalTime.of(6, 30))
                        .arrivalTime(LocalTime.of(8, 45))
                        .price(4999.0)
                        .totalSeats(180)
                        .availableSeats(142)
                        .status(FlightStatus.ACTIVE)
                        .build();
                flightRepository.save(f1);

                Flight f2 = Flight.builder()
                        .flightNumber("6E-458")
                        .flightName("IndiGo Shuttle")
                        .source("BOM")
                        .destination("BLR")
                        .flightDate(LocalDate.now().plusDays(2))
                        .departureTime(LocalTime.of(9, 15))
                        .arrivalTime(LocalTime.of(11, 5))
                        .price(3850.0)
                        .totalSeats(186)
                        .availableSeats(15)
                        .status(FlightStatus.ACTIVE)
                        .build();
                flightRepository.save(f2);

                Flight f3 = Flight.builder()
                        .flightNumber("UK-812")
                        .flightName("Vistara Premier")
                        .source("DEL")
                        .destination("DXB")
                        .flightDate(LocalDate.now().plusDays(3))
                        .departureTime(LocalTime.of(14, 0))
                        .arrivalTime(LocalTime.of(16, 30))
                        .price(18450.0)
                        .totalSeats(220)
                        .availableSeats(68)
                        .status(FlightStatus.ACTIVE)
                        .build();
                flightRepository.save(f3);
            }
        };
    }
}


package com.example.demo.students;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

import static java.time.Month.JANUARY;

@Configuration
public class StudentConfig {

    @Bean
    CommandLineRunner commandLineRunner(StudentRepository repository) {
        return args -> {
            Student mariam = new Student(
                    "Mariam",
                    "marian.jamal@gmail.com",
                    LocalDate.of(2002, JANUARY, 5)

            );

            Student alex = new Student(

                    "alex",
                    "alex.jamal@gmail.com",
                    LocalDate.of(2003, JANUARY, 5)

            );

            repository.saveAll(
                    List.of(mariam,alex)
            );

        };
    }

}

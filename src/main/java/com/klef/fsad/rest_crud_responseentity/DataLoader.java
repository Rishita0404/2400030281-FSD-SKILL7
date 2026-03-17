package com.klef.fsad.rest_crud_responseentity;

import com.klef.fsad.entity.Course;
import com.klef.fsad.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner seedCourses(CourseRepository repo) {
        return args -> {

            repo.save(new Course("Spring Boot Mastery","Alice Kumar","Backend","Complete Spring Boot guide",35,49.99,"Beginner"));

        };
    }
}
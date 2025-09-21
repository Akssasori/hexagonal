package com.clean.hexa.infrastructure.config;

import com.clean.hexa.adapters.outbound.messaging.StudentEventPublisher;
import com.clean.hexa.adapters.outbound.repositories.StudentRepository;
import com.clean.hexa.application.service.StudentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public StudentService studentService(StudentRepository repository,
                                         StudentEventPublisher eventPublisher) {
        return new StudentService(repository, eventPublisher);
    }
}

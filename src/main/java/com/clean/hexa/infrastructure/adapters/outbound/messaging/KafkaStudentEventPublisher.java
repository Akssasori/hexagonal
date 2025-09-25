package com.clean.hexa.infrastructure.adapters.outbound.messaging;

import com.clean.hexa.application.port.outbound.StudentEventPublisher;
import com.clean.hexa.domain.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaStudentEventPublisher implements StudentEventPublisher {

    private final KafkaTemplate<String, Student> kafkaTemplate;
    private static final String TOPIC = "student.created";


    @Override
    public void publishStudentCreated(Student student) {
        kafkaTemplate.send(TOPIC, student.getId().toString(), student);
    }
}

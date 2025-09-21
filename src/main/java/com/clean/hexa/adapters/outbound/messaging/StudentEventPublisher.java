package com.clean.hexa.adapters.outbound.messaging;

import com.clean.hexa.domain.model.Student;

public interface StudentEventPublisher {
    void publishStudentCreated(Student student);
}

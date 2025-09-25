package com.clean.hexa.application.port.outbound;

import com.clean.hexa.domain.model.Student;

public interface StudentEventPublisher {
    void publishStudentCreated(Student student);
}

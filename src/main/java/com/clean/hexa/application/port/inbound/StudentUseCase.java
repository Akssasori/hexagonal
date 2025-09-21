package com.clean.hexa.application.port.inbound;

import com.clean.hexa.domain.model.Student;

import java.util.List;

public interface StudentUseCase {

    Student createStudent(Student student);
    void deleteStudent(Long id);
    Student getById(Long id);
    List<Student> getAll();
    Student updateStudent(Long id, Student student);

}

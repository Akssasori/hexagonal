package com.clean.hexa.application.service;

import com.clean.hexa.application.port.inbound.StudentUseCase;
import com.clean.hexa.adapters.outbound.messaging.StudentEventPublisher;
import com.clean.hexa.adapters.outbound.repositories.StudentRepository;
import com.clean.hexa.domain.model.Student;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class StudentService implements StudentUseCase {

    private final StudentRepository repository;
    private final StudentEventPublisher eventPublisher;

    @Override
    public Student createStudent(Student student) {
        Student saved = repository.save(student);
        eventPublisher.publishStudentCreated(saved);
        return saved;
    }

    @Override
    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado"));
    }

    @Override
    public List<Student> getAll() {
        return repository.findAll();
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        getById(id);
        return repository.save(new Student(id, student.getName(),
                student.getCpf(), student.getBirthDate()));
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}

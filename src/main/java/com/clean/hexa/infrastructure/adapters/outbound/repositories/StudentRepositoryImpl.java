package com.clean.hexa.infrastructure.adapters.outbound.repositories;

import com.clean.hexa.infrastructure.adapters.outbound.entities.StudentEntity;
import com.clean.hexa.application.port.outbound.StudentRepository;
import com.clean.hexa.domain.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class StudentRepositoryImpl implements StudentRepository {

    private final SpringDataJpaStudentRepository jpaRepo;

    @Override
    public Student save(Student student) {
        StudentEntity entity = StudentEntity.builder()
                .id(student.getId())
                .name(student.getName())
                .cpf(student.getCpf())
                .birthDate(student.getBirthDate())
                .build();
        StudentEntity saved = jpaRepo.save(entity);
        return new Student(saved.getId(), saved.getName(), saved.getCpf(),
                saved.getBirthDate());
    }

    @Override
    public Optional<Student> findById(Long id) {
        return jpaRepo.findById(id)
                .map(e -> new Student(e.getId(), e.getName(),
                        e.getCpf(), e.getBirthDate()));
    }

    @Override
    public List<Student> findAll() {
        return jpaRepo.findAll().stream()
                .map(e -> new Student(e.getId(), e.getName(),
                        e.getCpf(), e.getBirthDate()))
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }

    @Override
    public boolean existsByCpf(String cpf) {
        return jpaRepo.existsByCpf(cpf);
    }
}

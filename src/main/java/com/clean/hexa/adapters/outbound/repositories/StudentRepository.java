package com.clean.hexa.adapters.outbound.repositories;

import com.clean.hexa.domain.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student);
    Optional<Student> findById(Long id);
    List<Student> findAll();
    void deleteById(Long id);
    boolean existsByCpf(String cpf);
}
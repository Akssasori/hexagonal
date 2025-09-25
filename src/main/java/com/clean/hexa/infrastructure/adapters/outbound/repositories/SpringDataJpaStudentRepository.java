package com.clean.hexa.infrastructure.adapters.outbound.repositories;

import com.clean.hexa.infrastructure.adapters.outbound.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataJpaStudentRepository extends JpaRepository<StudentEntity, Long> {

    boolean existsByCpf(String cpf);
}

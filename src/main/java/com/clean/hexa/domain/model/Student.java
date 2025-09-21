package com.clean.hexa.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Student {

    private final Long id;
    private final String name;
    private final String cpf;
    private final String birthDate;
}

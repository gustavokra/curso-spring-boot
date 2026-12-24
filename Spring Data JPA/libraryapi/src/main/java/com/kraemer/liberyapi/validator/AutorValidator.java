package com.kraemer.liberyapi.validator;

import com.kraemer.liberyapi.model.Autor;
import com.kraemer.liberyapi.repository.AutorRepository;
import org.springframework.stereotype.Component;

@Component
public class AutorValidator {

    private AutorRepository repository;

    public AutorValidator(AutorRepository repository) {
        this.repository = repository;
    }

    public void validar(Autor autor) {

    }
}

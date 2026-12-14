package com.kraemer.liberyapi.service;

import com.kraemer.liberyapi.model.Autor;
import com.kraemer.liberyapi.repository.AutorRepository;
import org.springframework.stereotype.Service;

@Service
public class AutorService {

    private AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    public Autor salvar(Autor autor) {
        return repository.save(autor);
    }



}

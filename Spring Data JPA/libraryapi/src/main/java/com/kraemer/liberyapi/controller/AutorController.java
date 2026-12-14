package com.kraemer.liberyapi.controller;


import com.kraemer.liberyapi.controller.dto.AutorDTO;
import com.kraemer.liberyapi.model.Autor;
import com.kraemer.liberyapi.service.AutorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("autores")
// http:localhost:8080/autores
public class AutorController {

    private AutorService service;

    public AutorController(AutorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity salvar(@RequestBody AutorDTO autor) {
        Autor autorEntidade = autor.mapearParaAutor();
        service.salvar(autorEntidade);
        return new ResponseEntity("Autor salvo com sucesso! " + autor, HttpStatus.CREATED);
    }
}

package com.example.demo.controllers;

import com.example.demo.dtos.PassagemRequestDTO;
import com.example.demo.models.Passagem;
import com.example.demo.services.PassagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;


@RestController
@RequestMapping("/passagens")
public class PassagemController {
    @Autowired
    private PassagemService passagemService;

    public PassagemController(PassagemService passagemService) {
        this.passagemService = passagemService;
    }

    @GetMapping
    public ResponseEntity<Object> listarPassagens() {
        return ResponseEntity.status(HttpStatus.OK).body(passagemService.listarPassagens());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> listarPassagensPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(passagemService.listarPassagensPorId(id));
    }


    @PostMapping
    public ResponseEntity<Object> adicionarPassagem(@RequestBody PassagemRequestDTO dto) {


        Long id = this.passagemService.adicionarPassagem(dto);


        return ResponseEntity.status(201).body(id);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizarPassagem(@PathVariable Long id, @RequestBody PassagemRequestDTO dto){

    }




    /*Crie o endpoint PUT /passagens/{id} utilizando a anotação de mapeamento de
    requisição adequada (da família @RequestMapping ou @PutMapping).
    No Service, busque a passagem pelo ID. Se existir, atualize os atributos com os dados
    recebidos do DTO e retorne o objeto atualizado.*/

}

package com.project.sistema_gestao.controller;

import com.project.sistema_gestao.custom_messages.ErrorMessage;
import com.project.sistema_gestao.entity.GestaoEntity;
import com.project.sistema_gestao.useCases.BuscarDespesaUseCase;
import com.project.sistema_gestao.useCases.CadastroDespesaUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/gestao")
public class GestaoController {

    //Injeção de dependência - Dependency Injection (DI)
    //O controller depende do use case para realizar o cadastro da despesa,
    //então o use case é injetado no controller para que ele possa ser utilizado
    @Autowired
    CadastroDespesaUseCase cadastroDespesaUseCase = new CadastroDespesaUseCase();

    @Autowired
    BuscarDespesaUseCase buscarDespesaUseCase = new BuscarDespesaUseCase();

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody GestaoEntity gestao){

        try {
            var result = cadastroDespesaUseCase.cadastrarDespesa(gestao);
            return ResponseEntity.ok(result);
        }catch (IllegalArgumentException e){
            var errorMessage = new ErrorMessage(e.getMessage(), "InvalidParameter");
            return ResponseEntity.status(400).body(errorMessage );
        }

    }

    @GetMapping("/{email}")
    public List<GestaoEntity> findByEmailAndDate(@PathVariable  String email, @RequestParam(required = false) LocalDate data){
        return buscarDespesaUseCase.buscarDespesas(email, data);
    }



}

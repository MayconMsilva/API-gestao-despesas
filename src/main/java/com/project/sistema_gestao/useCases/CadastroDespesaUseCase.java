package com.project.sistema_gestao.useCases;

import com.project.sistema_gestao.entity.GestaoEntity;
import com.project.sistema_gestao.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


//A anotação @Service indica que essa classe é um serviço, ou seja,
// uma classe que contém a lógica de negócio da aplicação.
@Service
public class CadastroDespesaUseCase {
    //SOLID - Single Responsibility Principle (SRP)
    //Essa classe tem a responsabilidade única de cadastrar uma despesa,
    // seguindo o princípio da responsabilidade
    //Essa classe pode ser chamada pelo controller para realizar o cadastro da despesa


    //Injeção de dependência - Dependency Injection (DI)
    //O use case depende do repositório para acessar os dados do banco de dados,
    //então o repositório é injetado no use case para que ele possa ser utilizado
    @Autowired
    private DespesaRepository despesaRepository;

    public GestaoEntity cadastrarDespesa(GestaoEntity gestao){

        if (gestao.getData() == null ||  gestao.getCategoria() == null || gestao.getEmail() == null){
            throw new IllegalArgumentException("O preenchimento dos dados é obrigatória");
        }

        gestao = despesaRepository.save(gestao);
        return gestao;

    }
}

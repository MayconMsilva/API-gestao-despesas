package com.project.sistema_gestao.useCases;

import com.project.sistema_gestao.controller.GestaoController;
import com.project.sistema_gestao.entity.GestaoEntity;
import com.project.sistema_gestao.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BuscarDespesaUseCase {

    @Autowired
    private DespesaRepository despesaRepository;

    public List<GestaoEntity> buscarDespesas(String email, LocalDate data) {

        List<GestaoEntity> despesas;
        if (data != null){
            despesas = despesaRepository.findByEmailAndData(email, data);
        }else {
            despesas = despesaRepository.findByEmail(email);
        }
       return despesas;
    }
}

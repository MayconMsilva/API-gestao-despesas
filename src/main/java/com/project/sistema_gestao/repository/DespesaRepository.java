package com.project.sistema_gestao.repository;

import com.project.sistema_gestao.entity.GestaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

//Repository - Repositório
//O repositório é responsável por acessar os dados do banco de dados e
// realizar as operações de CRUD (Create, Read, Update, Delete)
public interface DespesaRepository extends JpaRepository <GestaoEntity, UUID> {
    List<GestaoEntity> findByEmail(String email);
    List<GestaoEntity> findByEmailAndData(String email, LocalDate data);
}

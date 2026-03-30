package com.project.sistema_gestao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Table(name = "gestao")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GestaoEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)//gerar id automaticamente
    private UUID id;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private String categoria;

    @Column(nullable = false)
    private String email;

    @CreationTimestamp
    private LocalDate data_criacao;

    public UUID getId() {
        return id;
    }



    public LocalDate getData() {
        return data;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getEmail() {
        return email;
    }

}

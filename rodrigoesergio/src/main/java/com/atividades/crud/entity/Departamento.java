package com.atividades.crud.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "Departamento")
@Table(name = "tb_departamento")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_departamento")
    private String nome;

    @Column(name = "localizacao_departamento")
    private String localizacao;
}

package com.atividades.crud.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "Fornecedor")
@Table(name = "tb_fornecedor")
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_fantasia_fornecedor")
    private String nomeFantasia;

    @Column(name = "cnpj_fornecedor")
    private String cnpj;

    private String contato;
}

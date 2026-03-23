package com.atividades.crud.repository;
import com.atividades.crud.entity.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {}

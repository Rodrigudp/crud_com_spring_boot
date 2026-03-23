package com.atividades.crud.repository;
import com.atividades.crud.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {}

package com.atividades.crud.service;
import com.atividades.crud.entity.Tarefa;
import com.atividades.crud.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class TarefaService {
    @Autowired private TarefaRepository repository;
    public Tarefa criar(Tarefa t) { return repository.save(t); }
    public List<Tarefa> listarTodos() { return repository.findAll(); }
    public Optional<Tarefa> buscarPorId(Long id) { return repository.findById(id); }
    public void deletar(Long id) { repository.deleteById(id); }
}

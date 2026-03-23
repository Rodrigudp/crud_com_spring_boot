package com.atividades.crud.service;
import com.atividades.crud.entity.Projeto;
import com.atividades.crud.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class ProjetoService {
    @Autowired private ProjetoRepository repository;
    public Projeto criar(Projeto p) { return repository.save(p); }
    public List<Projeto> listarTodos() { return repository.findAll(); }
    public Optional<Projeto> buscarPorId(Long id) { return repository.findById(id); }
    public void deletar(Long id) { repository.deleteById(id); }
}

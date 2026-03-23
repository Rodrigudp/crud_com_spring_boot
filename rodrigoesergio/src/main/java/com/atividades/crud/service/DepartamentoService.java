package com.atividades.crud.service;
import com.atividades.crud.entity.Departamento;
import com.atividades.crud.repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class DepartamentoService {
    @Autowired private DepartamentoRepository repository;
    public Departamento criar(Departamento d) { return repository.save(d); }
    public List<Departamento> listarTodos() { return repository.findAll(); }
    public Optional<Departamento> buscarPorId(Long id) { return repository.findById(id); }
    public void deletar(Long id) { repository.deleteById(id); }
}

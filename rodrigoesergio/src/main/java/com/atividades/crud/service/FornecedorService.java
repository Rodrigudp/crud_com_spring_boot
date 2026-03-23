package com.atividades.crud.service;
import com.atividades.crud.entity.Fornecedor;
import com.atividades.crud.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class FornecedorService {
    @Autowired private FornecedorRepository repository;
    public Fornecedor criar(Fornecedor f) { return repository.save(f); }
    public List<Fornecedor> listarTodos() { return repository.findAll(); }
    public Optional<Fornecedor> buscarPorId(Long id) { return repository.findById(id); }
    public void deletar(Long id) { repository.deleteById(id); }
}

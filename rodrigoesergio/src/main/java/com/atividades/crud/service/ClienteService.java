package com.atividades.crud.service;
import com.atividades.crud.entity.Cliente;
import com.atividades.crud.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class ClienteService {
    @Autowired private ClienteRepository repository;
    public Cliente criar(Cliente c) { return repository.save(c); }
    public List<Cliente> listarTodos() { return repository.findAll(); }
    public Optional<Cliente> buscarPorId(Long id) { return repository.findById(id); }
    public void deletar(Long id) { repository.deleteById(id); }
}

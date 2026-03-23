package com.atividades.crud.controller;
import com.atividades.crud.entity.Cliente;
import com.atividades.crud.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired private ClienteService service;
    @PostMapping public ResponseEntity<Cliente> criar(@RequestBody Cliente c) { return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(c)); }
    @GetMapping public ResponseEntity<List<Cliente>> listarTodos() { return ResponseEntity.ok(service.listarTodos()); }
    @GetMapping("/{id}") public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) { return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> deletar(@PathVariable Long id) { service.deletar(id); return ResponseEntity.noContent().build(); }
}

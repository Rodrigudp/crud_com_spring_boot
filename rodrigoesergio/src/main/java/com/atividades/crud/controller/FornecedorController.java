package com.atividades.crud.controller;
import com.atividades.crud.entity.Fornecedor;
import com.atividades.crud.service.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {
    @Autowired private FornecedorService service;
    @PostMapping public ResponseEntity<Fornecedor> criar(@RequestBody Fornecedor f) { return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(f)); }
    @GetMapping public ResponseEntity<List<Fornecedor>> listarTodos() { return ResponseEntity.ok(service.listarTodos()); }
    @GetMapping("/{id}") public ResponseEntity<Fornecedor> buscarPorId(@PathVariable Long id) { return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> deletar(@PathVariable Long id) { service.deletar(id); return ResponseEntity.noContent().build(); }
}

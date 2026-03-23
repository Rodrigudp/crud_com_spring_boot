package com.atividades.crud.controller;
import com.atividades.crud.entity.Departamento;
import com.atividades.crud.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/departamentos")
public class DepartamentoController {
    @Autowired private DepartamentoService service;
    @PostMapping public ResponseEntity<Departamento> criar(@RequestBody Departamento d) { return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(d)); }
    @GetMapping public ResponseEntity<List<Departamento>> listarTodos() { return ResponseEntity.ok(service.listarTodos()); }
    @GetMapping("/{id}") public ResponseEntity<Departamento> buscarPorId(@PathVariable Long id) { return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> deletar(@PathVariable Long id) { service.deletar(id); return ResponseEntity.noContent().build(); }
}

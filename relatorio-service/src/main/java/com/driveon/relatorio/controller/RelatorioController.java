package com.driveon.relatorio.controller;

import com.driveon.relatorio.entity.Relatorio;
import com.driveon.relatorio.service.RelatorioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/relatorios")
@RequiredArgsConstructor
public class RelatorioController {
    
    private final RelatorioService relatorioService;
    
    @PostMapping
    public ResponseEntity<Relatorio> gerar(@Valid @RequestBody Relatorio relatorio) {
        return ResponseEntity.status(HttpStatus.CREATED).body(relatorioService.gerar(relatorio));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Relatorio> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(relatorioService.buscarPorId(id));
    }
    
    @GetMapping
    public ResponseEntity<List<Relatorio>> listarTodos() {
        return ResponseEntity.ok(relatorioService.listarTodos());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        relatorioService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

package com.driveon.contrato.controller;

import com.driveon.contrato.entity.Contrato;
import com.driveon.contrato.service.ContratoService;
import com.driveon.contrato.vo.NivelCombustivelInicial;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contratos")
@RequiredArgsConstructor
public class ContratoController {
    
    private final ContratoService contratoService;
    
    @PostMapping
    public ResponseEntity<Contrato> criar(@Valid @RequestBody Contrato contrato) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratoService.criar(contrato));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Contrato> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(contratoService.buscarPorId(id));
    }
    
    @GetMapping
    public ResponseEntity<List<Contrato>> listarTodos() {
        return ResponseEntity.ok(contratoService.listarTodas());
    }
    
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Contrato>> buscarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(contratoService.buscarPorCliente(clienteId));
    }
    
    @PutMapping("/{id}/devolucao")
    public ResponseEntity<Contrato> finalizarDevolucao(
            @PathVariable Long id,
            @RequestBody Map<String, Object> dados) {
        
        Integer kmFinal = (Integer) dados.get("quilometragemFinal");
        NivelCombustivelInicial.NivelCombustivel nivel = 
            NivelCombustivelInicial.NivelCombustivel.valueOf((String) dados.get("nivelCombustivelFinal"));
        
        return ResponseEntity.ok(contratoService.finalizarDevolucao(id, kmFinal, nivel));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        contratoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

package com.driveon.manutencao.controller;

import com.driveon.manutencao.entity.OrdemManutencao;
import com.driveon.manutencao.service.ManutencaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/manutencoes")
@RequiredArgsConstructor
public class ManutencaoController {
    
    private final ManutencaoService manutencaoService;
    
    @PostMapping
    public ResponseEntity<OrdemManutencao> criar(@Valid @RequestBody OrdemManutencao ordem) {
        return ResponseEntity.status(HttpStatus.CREATED).body(manutencaoService.criar(ordem));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrdemManutencao> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(manutencaoService.buscarPorId(id));
    }
    
    @GetMapping
    public ResponseEntity<List<OrdemManutencao>> listarTodas() {
        return ResponseEntity.ok(manutencaoService.listarTodas());
    }
    
    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<List<OrdemManutencao>> buscarPorVeiculo(@PathVariable Long veiculoId) {
        return ResponseEntity.ok(manutencaoService.buscarPorVeiculo(veiculoId));
    }
    
    @PatchMapping("/{id}/iniciar")
    public ResponseEntity<OrdemManutencao> iniciar(@PathVariable Long id) {
        return ResponseEntity.ok(manutencaoService.iniciar(id));
    }
    
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<OrdemManutencao> concluir(@PathVariable Long id) {
        return ResponseEntity.ok(manutencaoService.concluir(id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        manutencaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

package com.fernandes.veiculo.controller;

import com.fernandes.veiculo.entity.Veiculo;
import com.fernandes.veiculo.service.VeiculoService;
import com.fernandes.veiculo.vo.Categoria;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@RequiredArgsConstructor
public class VeiculoController {
    
    private final VeiculoService veiculoService;
    
    @PostMapping
    public ResponseEntity<Veiculo> criar(@Valid @RequestBody Veiculo veiculo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(veiculoService.criar(veiculo));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(veiculoService.buscarPorId(id));
    }
    
    @GetMapping
    public ResponseEntity<List<Veiculo>> listarTodos() {
        return ResponseEntity.ok(veiculoService.listarTodos());
    }
    
    @GetMapping("/disponiveis")
    public ResponseEntity<List<Veiculo>> listarDisponiveis() {
        return ResponseEntity.ok(veiculoService.listarDisponiveis());
    }
    
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Veiculo>> buscarPorCategoria(@PathVariable Categoria.TipoCategoria categoria) {
        return ResponseEntity.ok(veiculoService.buscarPorCategoria(categoria));
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<Veiculo>> buscarPorModelo(@RequestParam String modelo) {
        return ResponseEntity.ok(veiculoService.buscarPorModelo(modelo));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Veiculo> atualizar(@PathVariable Long id, @Valid @RequestBody Veiculo veiculo) {
        return ResponseEntity.ok(veiculoService.atualizar(id, veiculo));
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> alterarStatus(@PathVariable Long id, @RequestParam Veiculo.StatusVeiculo status) {
        veiculoService.alterarStatus(id, status);
        return ResponseEntity.noContent().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        veiculoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

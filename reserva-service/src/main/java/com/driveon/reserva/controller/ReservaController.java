package com.driveon.reserva.controller;

import com.driveon.reserva.entity.Reserva;
import com.driveon.reserva.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
public class ReservaController {
    
    private final ReservaService reservaService;
    
    @PostMapping
    public ResponseEntity<Reserva> criar(@Valid @RequestBody Reserva reserva) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaService.criar(reserva));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.buscarPorId(id));
    }
    
    @GetMapping
    public ResponseEntity<List<Reserva>> listarTodas() {
        return ResponseEntity.ok(reservaService.listarTodas());
    }
    
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Reserva>> buscarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(reservaService.buscarPorCliente(clienteId));
    }
    
    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<List<Reserva>> buscarPorVeiculo(@PathVariable Long veiculoId) {
        return ResponseEntity.ok(reservaService.buscarPorVeiculo(veiculoId));
    }
    
    @PatchMapping("/{id}/confirmar")
    public ResponseEntity<Reserva> confirmar(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.confirmar(id));
    }
    
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Reserva> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.cancelar(id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        reservaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

package com.driveon.faturamento.controller;

import com.driveon.faturamento.entity.*;
import com.driveon.faturamento.service.FaturamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/faturamento")
@RequiredArgsConstructor
public class FaturamentoController {
    
    private final FaturamentoService faturamentoService;
    
    @PostMapping("/pagamentos")
    public ResponseEntity<Pagamento> registrarPagamento(@Valid @RequestBody Pagamento pagamento) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(faturamentoService.registrarPagamento(pagamento));
    }
    
    @PatchMapping("/pagamentos/{id}/aprovar")
    public ResponseEntity<Pagamento> aprovarPagamento(@PathVariable Long id) {
        return ResponseEntity.ok(faturamentoService.aprovarPagamento(id));
    }
    
    @PostMapping("/faturas")
    public ResponseEntity<Fatura> gerarFatura(@Valid @RequestBody Fatura fatura) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(faturamentoService.gerarFatura(fatura));
    }
    
    @GetMapping("/pagamentos")
    public ResponseEntity<List<Pagamento>> listarPagamentos() {
        return ResponseEntity.ok(faturamentoService.listarPagamentos());
    }
    
    @GetMapping("/faturas")
    public ResponseEntity<List<Fatura>> listarFaturas() {
        return ResponseEntity.ok(faturamentoService.listarFaturas());
    }
}

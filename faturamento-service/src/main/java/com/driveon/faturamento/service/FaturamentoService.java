package com.driveon.faturamento.service;

import com.driveon.faturamento.entity.*;
import com.driveon.faturamento.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FaturamentoService {
    
    private final PagamentoRepository pagamentoRepository;
    private final FaturaRepository faturaRepository;
    
    @Transactional
    public Pagamento registrarPagamento(Pagamento pagamento) {
        if (pagamentoRepository.existsByContratoId(pagamento.getContratoId())) {
            throw new RuntimeException("Já existe pagamento para este contrato");
        }
        pagamento.setStatus(Pagamento.StatusPagamento.PENDENTE);
        return pagamentoRepository.save(pagamento);
    }
    
    @Transactional
    public Pagamento aprovarPagamento(Long id) {
        Pagamento pagamento = pagamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pagamento não encontrado"));
        pagamento.setStatus(Pagamento.StatusPagamento.APROVADO);
        pagamento.setDataPagamento(LocalDateTime.now());
        return pagamentoRepository.save(pagamento);
    }
    
    @Transactional
    public Fatura gerarFatura(Fatura fatura) {
        if (faturaRepository.existsByContratoId(fatura.getContratoId())) {
            throw new RuntimeException("Já existe fatura para este contrato");
        }
        return faturaRepository.save(fatura);
    }
    
    @Transactional(readOnly = true)
    public List<Pagamento> listarPagamentos() {
        return pagamentoRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Fatura> listarFaturas() {
        return faturaRepository.findAll();
    }
}

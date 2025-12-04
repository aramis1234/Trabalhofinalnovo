package com.driveon.contrato.service;

import com.driveon.contrato.entity.Contrato;
import com.driveon.contrato.repository.ContratoRepository;
import com.driveon.contrato.vo.NivelCombustivelInicial;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratoService {
    
    private final ContratoRepository contratoRepository;
    
    @Transactional
    public Contrato criar(Contrato contrato) {
        if (contratoRepository.existsByReservaId(contrato.getReservaId())) {
            throw new RuntimeException("Já existe contrato para esta reserva");
        }
        contrato.setStatus(Contrato.StatusContrato.ATIVO);
        contrato.setDataRetirada(LocalDateTime.now());
        return contratoRepository.save(contrato);
    }
    
    @Transactional(readOnly = true)
    public Contrato buscarPorId(Long id) {
        return contratoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrato não encontrado"));
    }
    
    @Transactional(readOnly = true)
    public List<Contrato> listarTodas() {
        return contratoRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Contrato> buscarPorCliente(Long clienteId) {
        return contratoRepository.findByClienteId(clienteId);
    }
    
    @Transactional
    public Contrato finalizarDevolucao(Long id, Integer kmFinal, 
                                       NivelCombustivelInicial.NivelCombustivel nivelFinal) {
        Contrato contrato = buscarPorId(id);
        
        if (contrato.getStatus() != Contrato.StatusContrato.ATIVO) {
            throw new RuntimeException("Apenas contratos ativos podem ser finalizados");
        }
        
        if (kmFinal < contrato.getQuilometragemInicial().getValor()) {
            throw new RuntimeException("Quilometragem final não pode ser menor que inicial");
        }
        
        contrato.setQuilometragemFinal(kmFinal);
        contrato.setNivelCombustivelFinal(nivelFinal);
        contrato.setDataDevolucao(LocalDateTime.now());
        contrato.setStatus(Contrato.StatusContrato.FINALIZADO);
        
        return contratoRepository.save(contrato);
    }
    
    @Transactional
    public void deletar(Long id) {
        Contrato contrato = buscarPorId(id);
        contratoRepository.delete(contrato);
    }
}

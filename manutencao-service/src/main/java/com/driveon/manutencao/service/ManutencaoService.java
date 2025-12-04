package com.driveon.manutencao.service;

import com.driveon.manutencao.entity.OrdemManutencao;
import com.driveon.manutencao.repository.OrdemManutencaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ManutencaoService {
    
    private final OrdemManutencaoRepository ordemManutencaoRepository;
    
    @Transactional
    public OrdemManutencao criar(OrdemManutencao ordem) {
        ordem.setStatus(OrdemManutencao.StatusManutencao.PENDENTE);
        return ordemManutencaoRepository.save(ordem);
    }
    
    @Transactional(readOnly = true)
    public OrdemManutencao buscarPorId(Long id) {
        return ordemManutencaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ordem não encontrada"));
    }
    
    @Transactional(readOnly = true)
    public List<OrdemManutencao> listarTodas() {
        return ordemManutencaoRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<OrdemManutencao> buscarPorVeiculo(Long veiculoId) {
        return ordemManutencaoRepository.findByVeiculoId(veiculoId);
    }
    
    @Transactional
    public OrdemManutencao iniciar(Long id) {
        OrdemManutencao ordem = buscarPorId(id);
        ordem.setStatus(OrdemManutencao.StatusManutencao.EM_ANDAMENTO);
        ordem.setDataInicio(LocalDateTime.now());
        return ordemManutencaoRepository.save(ordem);
    }
    
    @Transactional
    public OrdemManutencao concluir(Long id) {
        OrdemManutencao ordem = buscarPorId(id);
        ordem.setStatus(OrdemManutencao.StatusManutencao.CONCLUIDA);
        ordem.setDataConclusao(LocalDateTime.now());
        return ordemManutencaoRepository.save(ordem);
    }
    
    @Transactional
    public void deletar(Long id) {
        OrdemManutencao ordem = buscarPorId(id);
        ordemManutencaoRepository.delete(ordem);
    }
}

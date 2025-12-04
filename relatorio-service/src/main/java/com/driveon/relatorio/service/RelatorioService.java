package com.driveon.relatorio.service;

import com.driveon.relatorio.entity.Relatorio;
import com.driveon.relatorio.repository.RelatorioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RelatorioService {
    
    private final RelatorioRepository relatorioRepository;
    
    @Transactional
    public Relatorio gerar(Relatorio relatorio) {
        return relatorioRepository.save(relatorio);
    }
    
    @Transactional(readOnly = true)
    public Relatorio buscarPorId(Long id) {
        return relatorioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Relatório não encontrado"));
    }
    
    @Transactional(readOnly = true)
    public List<Relatorio> listarTodos() {
        return relatorioRepository.findAll();
    }
    
    @Transactional
    public void deletar(Long id) {
        Relatorio relatorio = buscarPorId(id);
        relatorioRepository.delete(relatorio);
    }
}

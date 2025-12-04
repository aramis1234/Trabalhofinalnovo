package com.driveon.manutencao.repository;

import com.driveon.manutencao.entity.OrdemManutencao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrdemManutencaoRepository extends JpaRepository<OrdemManutencao, Long> {
    
    List<OrdemManutencao> findByVeiculoId(Long veiculoId);
    
    List<OrdemManutencao> findByStatus(OrdemManutencao.StatusManutencao status);
    
    Long countByStatus(OrdemManutencao.StatusManutencao status);
}

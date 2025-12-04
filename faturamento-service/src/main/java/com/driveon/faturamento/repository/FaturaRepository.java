package com.driveon.faturamento.repository;

import com.driveon.faturamento.entity.Fatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FaturaRepository extends JpaRepository<Fatura, Long> {
    
    Optional<Fatura> findByContratoId(Long contratoId);
    
    Boolean existsByContratoId(Long contratoId);
}

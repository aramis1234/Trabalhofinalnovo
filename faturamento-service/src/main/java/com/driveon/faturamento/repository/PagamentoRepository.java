package com.driveon.faturamento.repository;

import com.driveon.faturamento.entity.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    
    Optional<Pagamento> findByContratoId(Long contratoId);
    
    List<Pagamento> findByStatus(Pagamento.StatusPagamento status);
    
    Boolean existsByContratoId(Long contratoId);
}

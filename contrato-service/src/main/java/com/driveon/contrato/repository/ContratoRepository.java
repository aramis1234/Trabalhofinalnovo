package com.driveon.contrato.repository;

import com.driveon.contrato.entity.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {
    
    Optional<Contrato> findByReservaId(Long reservaId);
    
    List<Contrato> findByClienteId(Long clienteId);
    
    List<Contrato> findByVeiculoId(Long veiculoId);
    
    List<Contrato> findByStatus(Contrato.StatusContrato status);
    
    Boolean existsByReservaId(Long reservaId);
}

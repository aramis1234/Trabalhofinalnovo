package com.driveon.reserva.repository;

import com.driveon.reserva.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    
    List<Reserva> findByClienteId(Long clienteId);
    
    List<Reserva> findByVeiculoId(Long veiculoId);
    
    List<Reserva> findByStatus(Reserva.StatusReserva status);
    
    @Query("SELECT r FROM Reserva r WHERE r.veiculoId = :veiculoId " +
           "AND r.status IN ('PENDENTE', 'CONFIRMADA') " +
           "AND ((r.periodo.dataInicio BETWEEN :dataInicio AND :dataFim) " +
           "OR (r.periodo.dataFim BETWEEN :dataInicio AND :dataFim) " +
           "OR (:dataInicio BETWEEN r.periodo.dataInicio AND r.periodo.dataFim))")
    List<Reserva> verificarDisponibilidade(Long veiculoId, LocalDate dataInicio, LocalDate dataFim);
    
    @Query("SELECT r FROM Reserva r WHERE r.periodo.dataInicio BETWEEN :inicio AND :fim")
    List<Reserva> buscarPorPeriodo(LocalDate inicio, LocalDate fim);
}

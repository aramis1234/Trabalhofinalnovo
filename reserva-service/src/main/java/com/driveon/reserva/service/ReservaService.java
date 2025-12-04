package com.driveon.reserva.service;

import com.driveon.reserva.entity.Reserva;
import com.driveon.reserva.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {
    
    private final ReservaRepository reservaRepository;
    
    @Transactional
    public Reserva criar(Reserva reserva) {
        if (!reserva.getPeriodo().isValido()) {
            throw new RuntimeException("Período inválido");
        }
        
        List<Reserva> conflitos = reservaRepository.verificarDisponibilidade(
            reserva.getVeiculoId(),
            reserva.getPeriodo().getDataInicio(),
            reserva.getPeriodo().getDataFim()
        );
        
        if (!conflitos.isEmpty()) {
            throw new RuntimeException("Veículo não disponível para o período");
        }
        
        Long dias = reserva.getPeriodo().calcularDias();
        reserva.getValorPrevisto().calcularValorTotal(dias);
        reserva.setStatus(Reserva.StatusReserva.PENDENTE);
        
        return reservaRepository.save(reserva);
    }
    
    @Transactional(readOnly = true)
    public Reserva buscarPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada"));
    }
    
    @Transactional(readOnly = true)
    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Reserva> buscarPorCliente(Long clienteId) {
        return reservaRepository.findByClienteId(clienteId);
    }
    
    @Transactional(readOnly = true)
    public List<Reserva> buscarPorVeiculo(Long veiculoId) {
        return reservaRepository.findByVeiculoId(veiculoId);
    }
    
    @Transactional
    public Reserva confirmar(Long id) {
        Reserva reserva = buscarPorId(id);
        if (reserva.getStatus() != Reserva.StatusReserva.PENDENTE) {
            throw new RuntimeException("Apenas reservas pendentes podem ser confirmadas");
        }
        reserva.setStatus(Reserva.StatusReserva.CONFIRMADA);
        return reservaRepository.save(reserva);
    }
    
    @Transactional
    public Reserva cancelar(Long id) {
        Reserva reserva = buscarPorId(id);
        reserva.setStatus(Reserva.StatusReserva.CANCELADA);
        return reservaRepository.save(reserva);
    }
    
    @Transactional
    public void deletar(Long id) {
        Reserva reserva = buscarPorId(id);
        reservaRepository.delete(reserva);
    }
}

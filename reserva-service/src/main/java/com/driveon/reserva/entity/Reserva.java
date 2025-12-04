package com.driveon.reserva.entity;

import com.driveon.reserva.vo.*;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Cliente é obrigatório")
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;
    
    @NotNull(message = "Veículo é obrigatório")
    @Column(name = "veiculo_id", nullable = false)
    private Long veiculoId;
    
    @Valid
    @Embedded
    private Periodo periodo;
    
    @Valid
    @Embedded
    private ValorPrevisto valorPrevisto;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusReserva status = StatusReserva.PENDENTE;
    
    @Size(max = 500)
    @Column(length = 500)
    private String observacoes;
    
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    @PrePersist
    protected void onCreate() {
        dataCriacao = LocalDateTime.now();
        dataAtualizacao = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        dataAtualizacao = LocalDateTime.now();
    }
    
    public enum StatusReserva {
        PENDENTE, CONFIRMADA, CANCELADA, FINALIZADA
    }
}

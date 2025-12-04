package com.driveon.contrato.entity;

import com.driveon.contrato.vo.*;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "contratos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contrato {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "reserva_id", nullable = false, unique = true)
    private Long reservaId;
    
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;
    
    @Column(name = "veiculo_id", nullable = false)
    private Long veiculoId;
    
    @Embedded
    private QuilometragemInicial quilometragemInicial;
    
    @Embedded
    private NivelCombustivelInicial nivelCombustivelInicial;
    
    @Column(name = "quilometragem_final")
    private Integer quilometragemFinal;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "nivel_combustivel_final", length = 20)
    private NivelCombustivelInicial.NivelCombustivel nivelCombustivelFinal;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusContrato status = StatusContrato.ATIVO;
    
    @Column(name = "data_retirada", nullable = false)
    private LocalDateTime dataRetirada;
    
    @Column(name = "data_devolucao")
    private LocalDateTime dataDevolucao;
    
    @Column(length = 1000)
    private String observacoes;
    
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @PrePersist
    protected void onCreate() {
        dataCriacao = LocalDateTime.now();
        dataRetirada = LocalDateTime.now();
    }
    
    public enum StatusContrato {
        ATIVO,
        FINALIZADO,
        CANCELADO
    }
}

package com.driveon.manutencao.entity;

import com.driveon.manutencao.vo.*;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ordens_manutencao")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdemManutencao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "veiculo_id", nullable = false)
    private Long veiculoId;
    
    @Embedded
    private TipoManutencao tipoManutencao;
    
    @Column(nullable = false, length = 500)
    private String descricao;
    
    @Embedded
    private CustoPrevisto custoPrevisto;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusManutencao status = StatusManutencao.PENDENTE;
    
    @Column(name = "data_inicio")
    private LocalDateTime dataInicio;
    
    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;
    
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @PrePersist
    protected void onCreate() {
        dataCriacao = LocalDateTime.now();
    }
    
    public enum StatusManutencao {
        PENDENTE,
        EM_ANDAMENTO,
        CONCLUIDA,
        CANCELADA
    }
}

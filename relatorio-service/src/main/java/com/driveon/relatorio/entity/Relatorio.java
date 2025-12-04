package com.driveon.relatorio.entity;

import com.driveon.relatorio.vo.*;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "relatorios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Relatorio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Embedded
    private TipoRelatorio tipoRelatorio;
    
    @Embedded
    private Periodo periodo;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String conteudo;
    
    @Column(name = "gerado_por", length = 100)
    private String geradoPor;
    
    @Column(name = "data_geracao", nullable = false)
    private LocalDateTime dataGeracao;
    
    @PrePersist
    protected void onCreate() {
        dataGeracao = LocalDateTime.now();
    }
}

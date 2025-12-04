package com.driveon.faturamento.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "faturas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fatura {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "contrato_id", nullable = false, unique = true)
    private Long contratoId;
    
    @Column(name = "valor_base", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorBase;
    
    @Column(name = "valor_km_extra", precision = 10, scale = 2)
    private BigDecimal valorKmExtra = BigDecimal.ZERO;
    
    @Column(name = "valor_combustivel", precision = 10, scale = 2)
    private BigDecimal valorCombustivel = BigDecimal.ZERO;
    
    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;
    
    @Column(name = "data_emissao", nullable = false)
    private LocalDateTime dataEmissao;
    
    @PrePersist
    protected void onCreate() {
        dataEmissao = LocalDateTime.now();
        calcularValorTotal();
    }
    
    public void calcularValorTotal() {
        valorTotal = valorBase
            .add(valorKmExtra != null ? valorKmExtra : BigDecimal.ZERO)
            .add(valorCombustivel != null ? valorCombustivel : BigDecimal.ZERO);
    }
}

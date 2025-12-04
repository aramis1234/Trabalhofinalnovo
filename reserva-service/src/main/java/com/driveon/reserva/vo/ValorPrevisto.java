package com.driveon.reserva.vo;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValorPrevisto {
    
    @Column(name = "valor_diaria", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorDiaria = BigDecimal.ZERO;
    
    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal = BigDecimal.ZERO;
    
    public void calcularValorTotal(Long dias) {
        if (valorDiaria != null && dias != null && dias > 0) {
            valorTotal = valorDiaria.multiply(BigDecimal.valueOf(dias));
        }
    }
}

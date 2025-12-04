package com.driveon.manutencao.vo;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustoPrevisto {
    
    @Column(name = "custo_previsto", precision = 10, scale = 2)
    private BigDecimal valor;
    
    @Column(name = "custo_real", precision = 10, scale = 2)
    private BigDecimal valorReal;
}

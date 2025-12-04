package com.fernandes.veiculo.vo;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_categoria", nullable = false, length = 20)
    private TipoCategoria tipo;
    
    @Column(name = "valor_diaria", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorDiaria;
    
    public enum TipoCategoria {
        ECONOMICO,
        COMPACTO,
        SEDAN,
        SUV,
        LUXO,
        VAN
    }
}

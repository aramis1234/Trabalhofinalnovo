package com.driveon.relatorio.vo;

import jakarta.persistence.*;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoRelatorio {
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_relatorio", nullable = false, length = 30)
    private Tipo tipo;
    
    public enum Tipo {
        RESERVAS,
        FATURAMENTO,
        FROTA,
        MANUTENCAO,
        CLIENTES,
        CONTRATOS
    }
}

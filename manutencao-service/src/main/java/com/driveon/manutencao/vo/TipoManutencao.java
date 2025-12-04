package com.driveon.manutencao.vo;

import jakarta.persistence.*;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoManutencao {
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_manutencao", nullable = false, length = 20)
    private Tipo tipo;
    
    public enum Tipo {
        PREVENTIVA,
        CORRETIVA,
        REVISAO,
        EMERGENCIAL
    }
}

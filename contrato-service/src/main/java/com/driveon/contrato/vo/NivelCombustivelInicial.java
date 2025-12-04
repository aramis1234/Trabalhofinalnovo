package com.driveon.contrato.vo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NivelCombustivelInicial {
    
    @NotNull(message = "Nível de combustível inicial é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(name = "combustivel_inicial", nullable = false, length = 20)
    private NivelCombustivel nivel;
    
    public enum NivelCombustivel {
        VAZIO, UM_QUARTO, MEIO, TRES_QUARTOS, CHEIO
    }
}

package com.driveon.contrato.vo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuilometragemInicial {
    
    @NotNull(message = "Quilometragem inicial é obrigatória")
    @Min(value = 0, message = "Quilometragem não pode ser negativa")
    @Column(name = "km_inicial", nullable = false)
    private Integer valor;
}

package com.driveon.reserva.vo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Periodo {
    
    @NotNull(message = "Data de início é obrigatória")
    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;
    
    @NotNull(message = "Data de fim é obrigatória")
    @Column(name = "data_fim", nullable = false)
    private LocalDate dataFim;
    
    public Long calcularDias() {
        if (dataInicio == null || dataFim == null) {
            return 0L;
        }
        return ChronoUnit.DAYS.between(dataInicio, dataFim);
    }
    
    public boolean isValido() {
        return dataInicio != null && dataFim != null && !dataFim.isBefore(dataInicio);
    }
}

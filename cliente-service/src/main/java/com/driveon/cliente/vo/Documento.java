package com.driveon.cliente.vo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Documento {
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_documento", nullable = false, length = 10)
    private TipoDocumento tipo;
    
    @NotBlank(message = "Número do documento é obrigatório")
    @Column(name = "numero_documento", nullable = false, unique = true, length = 20)
    private String numero;
    
    public enum TipoDocumento {
        CPF, CNPJ, RG, CNH
    }
}

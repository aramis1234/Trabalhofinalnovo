package com.driveon.faturamento.vo;

import jakarta.persistence.*;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormaPagamento {
    
    @Enumerated(EnumType.STRING)
    @Column(name = "forma_pagamento", nullable = false, length = 30)
    private Tipo tipo;
    
    @Column(name = "num_parcelas")
    private Integer numeroParcelas = 1;
    
    public enum Tipo {
        DINHEIRO,
        CARTAO_CREDITO,
        CARTAO_DEBITO,
        PIX,
        TRANSFERENCIA,
        BOLETO
    }
}

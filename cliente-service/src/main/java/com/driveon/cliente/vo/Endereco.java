package com.driveon.cliente.vo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Endereco {
    
    @NotBlank(message = "Logradouro é obrigatório")
    @Column(length = 200)
    private String logradouro;
    
    @Column(length = 10)
    private String numero;
    
    @Column(length = 100)
    private String complemento;
    
    @NotBlank(message = "Bairro é obrigatório")
    @Column(length = 100)
    private String bairro;
    
    @NotBlank(message = "Cidade é obrigatória")
    @Column(length = 100)
    private String cidade;
    
    @NotBlank(message = "Estado é obrigatório")
    @Column(length = 2)
    private String estado;
    
    @NotBlank(message = "CEP é obrigatório")
    @Column(length = 10)
    private String cep;
}

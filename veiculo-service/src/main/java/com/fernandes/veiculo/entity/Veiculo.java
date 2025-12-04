package com.fernandes.veiculo.entity;

import com.fernandes.veiculo.vo.*;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "veiculos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Veiculo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Modelo é obrigatório")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String modelo;
    
    @NotBlank(message = "Marca é obrigatória")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String marca;
    
    @NotNull(message = "Ano é obrigatório")
    @Min(value = 1900, message = "Ano inválido")
    @Max(value = 2100, message = "Ano inválido")
    @Column(nullable = false)
    private Integer ano;
    
    @Size(max = 30)
    @Column(length = 30)
    private String cor;
    
    @Valid
    @Embedded
    private Placa placa;
    
    @Valid
    @Embedded
    private Categoria categoria;
    
    @Min(value = 0, message = "Quilometragem não pode ser negativa")
    @Column(nullable = false)
    private Integer quilometragem = 0;
    
    @Column(name = "capacidade_tanque")
    private Integer capacidadeTanque = 50;
    
    @Column(nullable = false)
    private Boolean disponivel = true;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private StatusVeiculo status = StatusVeiculo.DISPONIVEL;
    
    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private LocalDateTime dataCadastro;
    
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    @PrePersist
    protected void onCreate() {
        dataCadastro = LocalDateTime.now();
        dataAtualizacao = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        dataAtualizacao = LocalDateTime.now();
    }
    
    public enum StatusVeiculo {
        DISPONIVEL, ALUGADO, MANUTENCAO, INATIVO
    }
}

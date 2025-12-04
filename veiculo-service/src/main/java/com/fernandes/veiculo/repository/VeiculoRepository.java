package com.fernandes.veiculo.repository;

import com.fernandes.veiculo.entity.Veiculo;
import com.fernandes.veiculo.vo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    
    Optional<Veiculo> findByPlacaNumero(String placa);
    
    List<Veiculo> findByDisponivelTrue();
    
    List<Veiculo> findByStatus(Veiculo.StatusVeiculo status);
    
    @Query("SELECT v FROM Veiculo v WHERE v.categoria.tipo = :tipo AND v.disponivel = true")
    List<Veiculo> buscarDisponiveisPorCategoria(Categoria.TipoCategoria tipo);
    
    @Query("SELECT v FROM Veiculo v WHERE LOWER(v.modelo) LIKE LOWER(CONCAT('%', :modelo, '%'))")
    List<Veiculo> buscarPorModelo(String modelo);
    
    Boolean existsByPlacaNumero(String placa);
    
    Long countByStatus(Veiculo.StatusVeiculo status);
}

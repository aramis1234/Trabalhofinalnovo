package com.driveon.cliente.repository;

import com.driveon.cliente.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    Optional<Cliente> findByDocumentoNumero(String numeroDocumento);
    
    Optional<Cliente> findByContatoEmail(String email);
    
    List<Cliente> findByAtivoTrue();
    
    @Query("SELECT c FROM Cliente c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    List<Cliente> buscarPorNome(String nome);
    
    Boolean existsByDocumentoNumero(String numeroDocumento);
    
    Boolean existsByContatoEmail(String email);
}

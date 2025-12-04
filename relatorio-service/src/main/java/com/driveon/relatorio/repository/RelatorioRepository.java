package com.driveon.relatorio.repository;

import com.driveon.relatorio.entity.Relatorio;
import com.driveon.relatorio.vo.TipoRelatorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RelatorioRepository extends JpaRepository<Relatorio, Long> {
    
    List<Relatorio> findByTipoRelatorioTipo(TipoRelatorio.Tipo tipo);
    
    List<Relatorio> findByGeradoPor(String geradoPor);
}

package com.fernandes.veiculo.service;

import com.fernandes.veiculo.entity.Veiculo;
import com.fernandes.veiculo.repository.VeiculoRepository;
import com.fernandes.veiculo.vo.Categoria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VeiculoService {
    
    private final VeiculoRepository veiculoRepository;
    
    @Transactional
    public Veiculo criar(Veiculo veiculo) {
        if (veiculoRepository.existsByPlacaNumero(veiculo.getPlaca().getNumero())) {
            throw new RuntimeException("Placa já cadastrada");
        }
        return veiculoRepository.save(veiculo);
    }
    
    @Transactional(readOnly = true)
    public Veiculo buscarPorId(Long id) {
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }
    
    @Transactional(readOnly = true)
    public List<Veiculo> listarTodos() {
        return veiculoRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Veiculo> listarDisponiveis() {
        return veiculoRepository.findByDisponivelTrue();
    }
    
    @Transactional(readOnly = true)
    public List<Veiculo> buscarPorCategoria(Categoria.TipoCategoria categoria) {
        return veiculoRepository.buscarDisponiveisPorCategoria(categoria);
    }
    
    @Transactional(readOnly = true)
    public List<Veiculo> buscarPorModelo(String modelo) {
        return veiculoRepository.buscarPorModelo(modelo);
    }
    
    @Transactional
    public Veiculo atualizar(Long id, Veiculo veiculoAtualizado) {
        Veiculo veiculo = buscarPorId(id);
        veiculo.setModelo(veiculoAtualizado.getModelo());
        veiculo.setMarca(veiculoAtualizado.getMarca());
        veiculo.setAno(veiculoAtualizado.getAno());
        veiculo.setCor(veiculoAtualizado.getCor());
        veiculo.setQuilometragem(veiculoAtualizado.getQuilometragem());
        veiculo.setCategoria(veiculoAtualizado.getCategoria());
        return veiculoRepository.save(veiculo);
    }
    
    @Transactional
    public void alterarStatus(Long id, Veiculo.StatusVeiculo novoStatus) {
        Veiculo veiculo = buscarPorId(id);
        veiculo.setStatus(novoStatus);
        veiculo.setDisponivel(novoStatus == Veiculo.StatusVeiculo.DISPONIVEL);
        veiculoRepository.save(veiculo);
    }
    
    @Transactional
    public void deletar(Long id) {
        Veiculo veiculo = buscarPorId(id);
        veiculoRepository.delete(veiculo);
    }
}

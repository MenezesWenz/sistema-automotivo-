package com.sistemaautomotivo.service;

import com.sistemaautomotivo.model.Veiculo;
import com.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SistemaAutomotivoService {

    @Autowired
    private VeiculoRepository repository;

    // Listar todos os veículos
    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    // Buscar por marca ou modelo (ignore case)
    public List<Veiculo> buscarPorMarcaOuModelo(String busca) {
        return repository.findByMarcaContainingIgnoreCaseOrModeloContainingIgnoreCase(busca, busca);
    }

    // Salvar veículo (novo)
    public Veiculo salvar(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    // Atualizar veículo existente
    public Veiculo atualizar(Veiculo veiculo) {
        if (veiculo.getId() == null) {
            throw new IllegalArgumentException("ID do veículo não pode ser nulo para atualizar");
        }
        Optional<Veiculo> existente = repository.findById(veiculo.getId());
        if (existente.isPresent()) {
            return repository.save(veiculo);
        } else {
            throw new RuntimeException("Veículo com ID " + veiculo.getId() + " não encontrado");
        }
    }

    // Deletar veículo pelo ID
    public void deletar(Long id) {
        Optional<Veiculo> veiculo = repository.findById(id);
        if (veiculo.isPresent()) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Veículo com ID " + id + " não encontrado");
        }
    }
}

package com.sistemaautomotivo.controller;

import com.sistemaautomotivo.model.Veiculo;
import com.sistemaautomotivo.service.SistemaAutomotivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin(origins = "*")
public class VeiculoApiController {

    @Autowired
    private SistemaAutomotivoService service;

    @GetMapping
    public List<Veiculo> listar(@RequestParam(required = false) String busca) {
        if (busca != null && !busca.isEmpty()) {
            return service.buscarPorMarcaOuModelo(busca);
        }
        return service.listarTodos();
    }

    @PostMapping
    public Veiculo salvar(@RequestBody Veiculo veiculo) {
        return service.salvar(veiculo);
    }

    // === NOVO ===
    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculo) {
        veiculo.setId(id);
        return service.atualizar(veiculo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
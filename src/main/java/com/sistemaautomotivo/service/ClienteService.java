package com.sistemaautomotivo.service;

import com.sistemaautomotivo.model.Cliente;
import com.sistemaautomotivo.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.logging.Logger;

@Service
public class ClienteService {

    private static final Logger logger = Logger.getLogger(ClienteService.class.getName());

    @Autowired
    private ClienteRepository repository;

    /**
     * Salva um novo cliente no banco de dados.
     * @param cliente Objeto Cliente recebido da requisição.
     * @return Cliente salvo no banco.
     */
    public Cliente salvar(Cliente cliente) {
        try {
            if (cliente == null) {
                throw new IllegalArgumentException("Cliente não pode ser nulo");
            }

            // Exemplo opcional de validação de campos
            if (cliente.getNome() == null || cliente.getNome().isBlank()) {
                throw new IllegalArgumentException("O nome do cliente é obrigatório");
            }

            Cliente salvo = repository.save(cliente);
            logger.info("✅ Cliente salvo com sucesso: " + salvo.getNome());
            return salvo;

        } catch (Exception e) {
            logger.severe("❌ Erro ao salvar cliente: " + e.getMessage());
            throw e; // deixa o controller lidar com a resposta HTTP adequada
        }
    }

    /**
     * Busca um cliente pelo ID.
     * @param id Identificador do cliente.
     * @return Cliente encontrado ou null se não existir.
     */
    public Optional<Cliente> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /**
     * Retorna todos os clientes cadastrados.
     * @return Lista de clientes.
     */
    public Iterable<Cliente> listarTodos() {
        return repository.findAll();
    }

    /**
     * Remove um cliente pelo ID.
     * @param id ID do cliente a ser removido.
     */
    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            logger.info("🗑️ Cliente removido com sucesso (ID: " + id + ")");
        } else {
            logger.warning("⚠️ Tentativa de remover cliente inexistente (ID: " + id + ")");
        }
    }
}

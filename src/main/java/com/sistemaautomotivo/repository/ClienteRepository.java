package com.sistemaautomotivo.repository;

import com.sistemaautomotivo.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}

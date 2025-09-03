package com.eloisapajehu.cadastro_de_clientes.infrastructure.repository;

import com.eloisapajehu.cadastro_de_clientes.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer>
{
    Optional<Cliente> findByCpf(String cpf);
    Optional<Cliente> findByNome(String nome);
    Optional<Cliente> findByEmail(String email);
}

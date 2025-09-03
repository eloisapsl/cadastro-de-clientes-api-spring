package com.eloisapajehu.cadastro_de_clientes.infrastructure.repository;

import com.eloisapajehu.cadastro_de_clientes.model.usuarios.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer>
{
    UserDetails findByNomeDeUsuario(String nomeDeUsuario);
}

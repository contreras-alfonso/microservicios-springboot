package org.alfonso.springcloud.msvc.usuarios.repositories;

import org.alfonso.springcloud.msvc.usuarios.models.entities.Usuario;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
    boolean existsByEmail(String email);
}

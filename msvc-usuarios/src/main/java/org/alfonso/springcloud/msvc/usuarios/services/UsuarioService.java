package org.alfonso.springcloud.msvc.usuarios.services;

import org.alfonso.springcloud.msvc.usuarios.models.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> listar();

    Optional<Usuario> buscarPorId(Long id);

    Usuario guardar(Usuario usuario);

    void eliminar(Long id);

    boolean existePorEmail(String email);

    List<Usuario> listarPorIds(Iterable<Long> ids);

}

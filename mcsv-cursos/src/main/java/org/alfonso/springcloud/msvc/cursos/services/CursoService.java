package org.alfonso.springcloud.msvc.cursos.services;

import org.alfonso.springcloud.msvc.cursos.models.Usuario;
import org.alfonso.springcloud.msvc.cursos.models.entities.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoService {
    List<Curso> listar();

    Optional<Curso> obtenerPorId(Long id);

    Optional<Curso> obtenerPorIdConUsuarios(Long id);

    Curso guardar(Curso curso);

    void eliminar(Long id);

    Optional<Usuario> asignarUsuario(Usuario usuario, Long cursoId);

    Optional<Usuario> crearUsuario(Usuario usuario, Long cursoId);

    Optional<Usuario> desasignarUsuario(Usuario usuario, Long cursoId);

    void eliminarCursoUsuarioPorId(Long id);

}

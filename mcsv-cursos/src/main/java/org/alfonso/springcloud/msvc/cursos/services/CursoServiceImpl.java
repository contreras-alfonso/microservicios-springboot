package org.alfonso.springcloud.msvc.cursos.services;

import org.alfonso.springcloud.msvc.cursos.clients.UsuarioClientRest;
import org.alfonso.springcloud.msvc.cursos.models.Usuario;
import org.alfonso.springcloud.msvc.cursos.models.entities.Curso;
import org.alfonso.springcloud.msvc.cursos.models.entities.CursoUsuario;
import org.alfonso.springcloud.msvc.cursos.repositories.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository repository;
    @Autowired
    private UsuarioClientRest client;

    @Override
    @Transactional(readOnly = true)
    public List<Curso> listar() {
        return (List<Curso>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Curso> obtenerPorId(Long id) {
        Optional<Curso> optionalCurso = repository.findById(id);
        if (optionalCurso.isPresent()) {
            Curso cursoDb = optionalCurso.orElseThrow();
            if (!cursoDb.getCursoUsuarios().isEmpty()) {
                List<Long> ids = cursoDb.getCursoUsuarios().stream().map(CursoUsuario::getId).collect(Collectors.toList());
                List<Usuario> usuarios = client.obtenerAlumnosPorCurso(ids);
                cursoDb.setUsuarios(usuarios);
            }
            return Optional.of(cursoDb);
        }
        return Optional.empty();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Curso> obtenerPorIdConUsuarios(Long id) {
        Optional<Curso> optionalCurso = repository.findById(id);
        if (optionalCurso.isPresent()) {
            Curso cursoDb = optionalCurso.orElseThrow();
            if (!cursoDb.getCursoUsuarios().isEmpty()) {
                List<Long> ids = cursoDb.getCursoUsuarios().stream().map(CursoUsuario::getUsuarioId).collect(Collectors.toList());
                List<Usuario> usuarios = client.obtenerAlumnosPorCurso(ids);
                cursoDb.setUsuarios(usuarios);
            }
            return Optional.of(cursoDb);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Curso guardar(Curso curso) {
        return repository.save(curso);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public Optional<Usuario> asignarUsuario(Usuario usuario, Long cursoId) {
        Optional<Curso> optionalCurso = repository.findById(cursoId);
        if (optionalCurso.isPresent()) {
            Usuario usuarioMsvc = client.obtenerPorId(usuario.getId());
            Curso cursoDb = optionalCurso.orElseThrow();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMsvc.getId());
            cursoDb.addCursoUsuario(cursoUsuario);
            repository.save(cursoDb);
            return Optional.of(usuarioMsvc);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Usuario> crearUsuario(Usuario usuario, Long cursoId) {
        Optional<Curso> optionalCurso = repository.findById(cursoId);
        if (optionalCurso.isPresent()) {
            Usuario usuarioMsvc = client.crear(usuario);
            Curso cursoDb = optionalCurso.orElseThrow();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMsvc.getId());
            cursoDb.addCursoUsuario(cursoUsuario);
            repository.save(cursoDb);
            return Optional.of(usuarioMsvc);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Usuario> desasignarUsuario(Usuario usuario, Long cursoId) {
        Optional<Curso> optionalCurso = repository.findById(cursoId);
        if (optionalCurso.isPresent()) {
            Usuario usuarioMsvc = client.obtenerPorId(usuario.getId());
            Curso cursoDb = optionalCurso.orElseThrow();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMsvc.getId());
            cursoDb.removeCursoUsuario(cursoUsuario);
            repository.save(cursoDb);
            return Optional.of(usuarioMsvc);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public void eliminarCursoUsuarioPorId(Long id) {
        repository.eliminarCursoUsuarioPorId(id);
    }
}

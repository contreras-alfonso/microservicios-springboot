package org.alfonso.springcloud.msvc.cursos.controllers;

import feign.FeignException;
import jakarta.validation.Valid;
import org.alfonso.springcloud.msvc.cursos.models.Usuario;
import org.alfonso.springcloud.msvc.cursos.models.entities.Curso;
import org.alfonso.springcloud.msvc.cursos.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cursos")
public class CursoController extends ValidationController {

    @Autowired
    private CursoService service;

    @GetMapping
    public ResponseEntity<List<Curso>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Curso curso, BindingResult result) {
        if (result.hasFieldErrors()) {
            return validation(result);
        }
        Curso cursoDb = service.guardar(curso);
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoDb);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@RequestBody Curso curso, @PathVariable Long id) {
        Optional<Curso> cursoOptional = service.obtenerPorId(id);
        if (cursoOptional.isPresent()) {
            Curso cursoDb = cursoOptional.orElseThrow();
            cursoDb.setName(curso.getName());
            return ResponseEntity.ok().body(service.guardar(cursoDb));
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Curso> cursoOptional = service.obtenerPorId(id);
        if (cursoOptional.isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/asignar-usuario/{cursoId}")
    public ResponseEntity<?> asignarUsuario(@RequestBody Usuario usuario, @PathVariable Long cursoId) {
        Optional<Usuario> optionalUsuario;
        try {
            optionalUsuario = service.asignarUsuario(usuario, cursoId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.singletonMap("msg", "No existe el usuario por el id o error en la comunicación: " + e.getMessage()));
        }
        return optionalUsuario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }


    @PostMapping("/crear-usuario/{cursoId}")
    public ResponseEntity<?> crearUsuario(@RequestBody Usuario usuario, @PathVariable Long cursoId) {
        Optional<Usuario> optionalUsuario;
        try {
            optionalUsuario = service.crearUsuario(usuario, cursoId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.singletonMap("msg", "No se pudo crear el usuario o error en la comunicación: " + e.getMessage()));
        }
        return optionalUsuario.map(user -> ResponseEntity.status(HttpStatus.CREATED).body(user)).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/desasignar-usuario/{cursoId}")
    public ResponseEntity<?> desasignarUsuario(@RequestBody Usuario usuario, @PathVariable Long cursoId) {
        Optional<Usuario> optionalUsuario;
        try {
            optionalUsuario = service.desasignarUsuario(usuario, cursoId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.singletonMap("msg", "No existe el usuario por el id o error en la comunicación: " + e.getMessage()));
        }
        return optionalUsuario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/curso-details/{id}")
    public ResponseEntity<?> obtenerPorIdConUsuarios(@PathVariable Long id) {

        Optional<Curso> optionalCurso;
        try {
            optionalCurso = service.obtenerPorIdConUsuarios(id);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.singletonMap("msg", "No existe el curso por el id o error en la comunicación: " + e.getMessage()));
        }
        return optionalCurso.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/eliminar-cursos-ids/{id}")
    public ResponseEntity<Void> eliminarCursoUsuarioPorId(@PathVariable Long id) {
        service.eliminarCursoUsuarioPorId(id);
        return ResponseEntity.noContent().build();
    }


}

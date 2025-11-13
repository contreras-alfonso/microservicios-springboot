package org.alfonso.springcloud.msvc.cursos.clients;

import org.alfonso.springcloud.msvc.cursos.models.Usuario;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "mcsv-usuarios")
public interface UsuarioClientRest {
    @GetMapping("/api/usuarios/{id}")
    Usuario obtenerPorId(@PathVariable Long id);

    @PostMapping("/api/usuarios")
    Usuario crear(@RequestBody Usuario usuario);

    @GetMapping("/api/usuarios")
    List<Usuario> obtenerAlumnosPorCurso(@RequestParam(required = false) List<Long> ids);
}

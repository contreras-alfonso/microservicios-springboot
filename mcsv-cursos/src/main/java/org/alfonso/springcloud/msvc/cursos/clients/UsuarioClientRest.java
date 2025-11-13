package org.alfonso.springcloud.msvc.cursos.clients;

import org.alfonso.springcloud.msvc.cursos.models.Usuario;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "mcsv-usuarios", url = "${msvc.usuarios.url}/api/usuarios")
public interface UsuarioClientRest {
    @GetMapping("/{id}")
    Usuario obtenerPorId(@PathVariable Long id);

    @PostMapping
    Usuario crear(@RequestBody Usuario usuario);

    @GetMapping
    List<Usuario> obtenerAlumnosPorCurso(@RequestParam(required = false) List<Long> ids);
}

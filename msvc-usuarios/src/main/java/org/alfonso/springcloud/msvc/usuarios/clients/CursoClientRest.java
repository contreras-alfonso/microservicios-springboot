package org.alfonso.springcloud.msvc.usuarios.clients;

import org.alfonso.springcloud.msvc.usuarios.models.Curso;
import org.alfonso.springcloud.msvc.usuarios.models.entities.Usuario;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "mcsv-cursos", url = "${mcsv-cursos.url}/api/cursos")
public interface CursoClientRest {
    @DeleteMapping("/eliminar-cursos-ids/{id}")
    void eliminarCursoUsuarioPorId(@PathVariable Long id) ;
}

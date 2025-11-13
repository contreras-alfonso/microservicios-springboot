package org.alfonso.springcloud.msvc.usuarios.controllers;

import jakarta.validation.Valid;
import org.alfonso.springcloud.msvc.usuarios.models.entities.Usuario;
import org.alfonso.springcloud.msvc.usuarios.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController extends ValidationController {

    @Autowired
    private UsuarioService service;

    @Autowired
    private ApplicationContext context;

    @Autowired
    private Environment env;

    @GetMapping("/crash")
    public void crash() {
        ((ConfigurableApplicationContext) context).close();
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> listar(@RequestParam(required = false) List<Long> ids) {
        List<Usuario> usuarios;
        if (ids != null && !ids.isEmpty()) {
            usuarios = service.listarPorIds(ids);
        } else {
            usuarios = service.listar();
        }
        Map<String,Object> response = new HashMap<>();
        response.put("usuarios", usuarios);
        response.put("podinfo", env.getProperty("MY_POD_NAME") + ": " + env.getProperty("MY_POD_IP"));
        response.put("texto", env.getProperty("config.texto"));
        return ResponseEntity.ok().body(response);
     //   return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(@PathVariable Long id) {
        Optional<Usuario> usuarioOptional = service.buscarPorId(id);
        return usuarioOptional.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<?> crear(@Valid @RequestBody Usuario usuario, BindingResult result) {
        if (result.hasFieldErrors()) {
            return validation(result);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(usuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> editar(@RequestBody Usuario usuario, @PathVariable Long id) {
        Optional<Usuario> usuarioOptional = service.buscarPorId(id);
        if (usuarioOptional.isPresent()) {
            Usuario usuarioDB = usuarioOptional.orElseThrow();
            usuarioDB.setNombre(usuario.getNombre());
            usuarioDB.setEmail(usuario.getEmail());
            usuarioDB.setPassword(usuario.getPassword());
            Usuario usuarioSave = service.guardar(usuarioDB);
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioSave);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Usuario> usuarioOptional = service.buscarPorId(id);
        if (usuarioOptional.isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}

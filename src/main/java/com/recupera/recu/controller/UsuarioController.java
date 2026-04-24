package com.recupera.recu.controller;

import com.recupera.recu.entity.Usuario;
import com.recupera.recu.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Usuario> crearUsuario(@RequestParam String nombre) {
        Usuario usuario = usuarioService.crearUsuario(nombre);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<Usuario> obtenerUsuario(@PathVariable Long usuarioId) {
        Usuario usuario = usuarioService.obtenerUsuario(usuarioId);
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuario);
    }

    @PutMapping("/{usuarioId}/desactivar")
    public ResponseEntity<Void> desactivarUsuario(@PathVariable Long usuarioId) {
        try {
            usuarioService.desactivarUsuario(usuarioId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
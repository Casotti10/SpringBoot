package br.com.br.calorias.controller;

import br.com.br.calorias.model.Usuario;
import br.com.br.calorias.repository.UsuarioRepository;
import br.com.br.calorias.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping ("/usuarios")
    @ResponseStatus(HttpStatus.CREATED )
    public Usuario salvar (@RequestBody Usuario usuario) {
        return usuarioService.salvarUsuario(usuario);

    }

    @GetMapping ("/usuarios")
    @ResponseStatus(HttpStatus.OK)
    public List<Usuario> listarTodos() {
        return usuarioService.listarTodos();
    }

    @GetMapping ("/usuarios/{id}") //  http://localhost:8080/api/usuarios/14
    @ResponseStatus(HttpStatus.OK)
    public Usuario buscarPorId (@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    @DeleteMapping ("/usuarios/{usuarioId")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir (@PathVariable Long usuarioId) {
         usuarioService.excluir(usuarioId);
    }

    @PutMapping ("/usuarios")
    @ResponseStatus(HttpStatus.OK)
    public Usuario atualizar (@RequestBody Usuario usuario) {
        return usuarioService.atualizar(usuario);
    }
}

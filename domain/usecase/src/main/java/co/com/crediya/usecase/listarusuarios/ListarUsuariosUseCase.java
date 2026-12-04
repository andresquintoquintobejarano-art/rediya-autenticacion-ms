package co.com.crediya.usecase.listarusuarios;

import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ListarUsuariosUseCase {

    private final UsuarioRepository repository;

    public List<Usuario> ejecutar() {
        return repository.listar();
    }
}

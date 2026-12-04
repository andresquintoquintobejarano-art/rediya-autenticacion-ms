package co.com.crediya.usecase.crearusuario;

import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearUsuarioUseCase {

    private final UsuarioRepository repository;

    public Usuario ejecutar(Usuario usuario) {
        if (repository.existePorCorreo(usuario.getCorreo())) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }
        return repository.guardar(usuario);
    }
}

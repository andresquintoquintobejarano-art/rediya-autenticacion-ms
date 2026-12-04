package co.com.crediya.usecase.editarusuario;

import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

import java.util.NoSuchElementException;

@RequiredArgsConstructor
public class EditarUsuarioUseCase {

    private final UsuarioRepository repository;

    public Usuario ejecutar(Long id, Usuario datos) {
        Usuario actual = repository.buscarPorId(id)
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
        return repository.guardar(actual.toBuilder()
                .nombre(datos.getNombre())
                .correo(datos.getCorreo())
                .build());
    }
}

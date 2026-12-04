package co.com.crediya.usecase.consultarusuario;

import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

import java.util.NoSuchElementException;

@RequiredArgsConstructor
public class ConsultarUsuarioUseCase {

    private final UsuarioRepository repository;

    public Usuario ejecutar(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
    }
}

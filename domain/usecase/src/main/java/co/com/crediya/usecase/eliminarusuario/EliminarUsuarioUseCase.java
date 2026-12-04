package co.com.crediya.usecase.eliminarusuario;

import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

import java.util.NoSuchElementException;

@RequiredArgsConstructor
public class EliminarUsuarioUseCase {

    private final UsuarioRepository repository;

    public void ejecutar(Long id) {
        repository.buscarPorId(id)
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
        repository.eliminar(id);
    }
}

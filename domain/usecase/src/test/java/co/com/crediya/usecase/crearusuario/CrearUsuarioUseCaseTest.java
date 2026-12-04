package co.com.crediya.usecase.crearusuario;

import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CrearUsuarioUseCaseTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private CrearUsuarioUseCase useCase;

    @Test
    void guardaElUsuarioCuandoElCorreoEsNuevo() {
        Usuario entrada = Usuario.builder().nombre("Ana").correo("ana@mail.com").build();
        Usuario guardado = entrada.toBuilder().id(1L).build();
        when(repository.existePorCorreo("ana@mail.com")).thenReturn(false);
        when(repository.guardar(entrada)).thenReturn(guardado);

        Usuario resultado = useCase.ejecutar(entrada);

        assertEquals(1L, resultado.getId());
        verify(repository).guardar(entrada);
    }

    @Test
    void lanzaExcepcionCuandoElCorreoYaExiste() {
        Usuario entrada = Usuario.builder().nombre("Ana").correo("ana@mail.com").build();
        when(repository.existePorCorreo("ana@mail.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> useCase.ejecutar(entrada));

        verify(repository, never()).guardar(any());
    }
}

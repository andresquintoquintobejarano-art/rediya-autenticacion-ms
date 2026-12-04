package co.com.crediya.api;

import co.com.crediya.api.dto.UsuarioRequest;
import co.com.crediya.api.dto.UsuarioResponse;
import co.com.crediya.usecase.consultarusuario.ConsultarUsuarioUseCase;
import co.com.crediya.usecase.crearusuario.CrearUsuarioUseCase;
import co.com.crediya.usecase.editarusuario.EditarUsuarioUseCase;
import co.com.crediya.usecase.eliminarusuario.EliminarUsuarioUseCase;
import co.com.crediya.usecase.listarusuarios.ListarUsuariosUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final CrearUsuarioUseCase crearUseCase;
    private final ConsultarUsuarioUseCase consultarUseCase;
    private final ListarUsuariosUseCase listarUseCase;
    private final EditarUsuarioUseCase editarUseCase;
    private final EliminarUsuarioUseCase eliminarUseCase;
    private final UsuarioDtoMapper mapper;

    @PostMapping
    public ResponseEntity<UsuarioResponse> crear(@Valid @RequestBody UsuarioRequest request) {
        var creado = crearUseCase.ejecutar(mapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(creado));
    }

    @GetMapping("/{id}")
    public UsuarioResponse consultar(@PathVariable("id") Long id) {
        return mapper.toResponse(consultarUseCase.ejecutar(id));
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return listarUseCase.ejecutar().stream().map(mapper::toResponse).toList();
    }

    @PutMapping("/{id}")
    public UsuarioResponse editar(@PathVariable("id") Long id, @Valid @RequestBody UsuarioRequest request) {
        return mapper.toResponse(editarUseCase.ejecutar(id, mapper.toDomain(request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("id") Long id) {
        eliminarUseCase.ejecutar(id);
    }
}

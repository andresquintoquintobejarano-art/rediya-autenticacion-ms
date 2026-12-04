package co.com.crediya.api;

import co.com.crediya.api.dto.UsuarioRequest;
import co.com.crediya.api.dto.UsuarioResponse;
import co.com.crediya.model.usuario.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioDtoMapper {
    Usuario toDomain(UsuarioRequest request);
    UsuarioResponse toResponse(Usuario usuario);
}

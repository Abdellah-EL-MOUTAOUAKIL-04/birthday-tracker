package ma.abdellah_el_moutaouakil.mapper;

import ma.abdellah_el_moutaouakil.dto.response.UserResponse;
import ma.abdellah_el_moutaouakil.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface UserMapper {
    UserResponse toResponse(User user);
}

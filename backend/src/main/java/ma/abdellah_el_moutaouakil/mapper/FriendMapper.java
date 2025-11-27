package ma.abdellah_el_moutaouakil.mapper;

import ma.abdellah_el_moutaouakil.dto.response.FriendResponse;
import ma.abdellah_el_moutaouakil.entities.Friend;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface FriendMapper {
    FriendResponse toResponse(Friend friend);
    List<FriendResponse> toResponseList(List<Friend> friends);
}

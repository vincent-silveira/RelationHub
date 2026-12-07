package com.project.relation.hub.mapper;

import com.project.relation.hub.dto.user.UserFetchResponseDTO;
import com.project.relation.hub.dto.user.UserSaveRequestDTO;
import com.project.relation.hub.dto.user.UserUpdateRequestDTO;
import com.project.relation.hub.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toSaveEntity(UserSaveRequestDTO dto);

    UserFetchResponseDTO toResponseDTO(User user);
}

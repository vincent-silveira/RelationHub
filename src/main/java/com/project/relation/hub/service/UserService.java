package com.project.relation.hub.service;

import com.project.relation.hub.dto.user.UserFetchResponseDTO;
import com.project.relation.hub.dto.user.UserSaveRequestDTO;
import com.project.relation.hub.dto.user.UserUpdateRequestDTO;

public interface UserService {

    void saveUser(UserSaveRequestDTO userDTO);

    void updateUser(Long id, UserUpdateRequestDTO userDTO);

    UserFetchResponseDTO findUser(Long id);
}

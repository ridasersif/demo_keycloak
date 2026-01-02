package com.jakatra.demokeyclok.mapper;

import com.jakatra.demokeyclok.dto.UserDTO;
import com.jakatra.demokeyclok.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDto(User user);

    User toEntity(UserDTO userDTO);
}

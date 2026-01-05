package org.example.qurankareem.mapper;

import org.example.qurankareem.dto.UserDto;
import org.example.qurankareem.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User map(UserDto userDto);

    UserDto userToUserDTO(User user);

    List<UserDto> map(List<User> users);
}

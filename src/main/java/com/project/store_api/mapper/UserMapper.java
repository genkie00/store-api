package com.project.store_api.mapper;

import com.project.store_api.dto.request.SignUpRequestDto;
import com.project.store_api.dto.response.UserResponseDto;
import com.project.store_api.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDto toDto(User user);
    User toEntity(SignUpRequestDto signUpRequestDto);
}

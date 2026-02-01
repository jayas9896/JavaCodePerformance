package com.example.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.example.model.UserDto;
import com.example.model.UserEntity;

@Mapper
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toDto(UserEntity entity);
    UserEntity toEntity(UserDto dto);
}

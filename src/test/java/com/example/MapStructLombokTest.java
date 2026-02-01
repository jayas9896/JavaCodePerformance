package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.example.model.UserEntity;
import com.example.model.UserDto;
import com.example.mapper.UserMapper;

class MapStructLombokTest {

    @Test
    void mapEntityToDto() {
        UserEntity e = new UserEntity();
        e.setId(1L);
        e.setName("Alice");
        e.setEmail("alice@example.com");

        UserDto dto = UserMapper.INSTANCE.toDto(e);
        Assertions.assertEquals(e.getId(), dto.getId());
        Assertions.assertEquals(e.getName(), dto.getName());
        Assertions.assertEquals(e.getEmail(), dto.getEmail());
    }
}

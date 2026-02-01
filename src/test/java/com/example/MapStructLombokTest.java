package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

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

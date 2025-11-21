package com.example.platform.identity.infrastructure.persistence;

import com.example.platform.identity.domain.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {
    @Mapping(target = "passwordHash", source = "passwordHash")
    UserJpaEntity toJpaEntity(User user);

    User toDomain(UserJpaEntity entity);
}


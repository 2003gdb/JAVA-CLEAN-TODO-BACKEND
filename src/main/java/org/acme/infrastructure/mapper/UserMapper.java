package org.acme.infrastructure.mapper;

import org.acme.domain.models.User;
import org.acme.infrastructure.entities.UserEntity;

public class UserMapper {

    public static User toDomain(UserEntity entity) {
        User user = new User();
        user.setId(entity.getId());
        user.setFirebaseUuid(entity.getFirebaseUuid());
        user.setEmail(entity.getEmail());
        user.setNombre(entity.getNombre());
        user.setApellido(entity.getApellido());
        user.setDeleted(entity.isDeleted());
        user.setCreatedAt(entity.getCreatedAt());
        user.setUpdatedAt(entity.getUpdatedAt());
        return user;
    }

    public static UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setFirebaseUuid(user.getFirebaseUuid());
        entity.setEmail(user.getEmail());
        entity.setNombre(user.getNombre());
        entity.setApellido(user.getApellido());
        entity.setDeleted(user.isDeleted());
        entity.setCreatedAt(user.getCreatedAt());
        entity.setUpdatedAt(user.getUpdatedAt());
        return entity;
    }
}

package org.acme.infrastructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.acme.domain.models.User;
import org.acme.domain.repository.UserRepository;
import org.acme.infrastructure.entities.UserEntity;
import org.acme.infrastructure.mapper.UserMapper;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class UserRepositoryImpl implements UserRepository, PanacheRepositoryBase<UserEntity, UUID> {

    @Override
    @Transactional
    public User save(User user) {
        UserEntity entity = UserMapper.toEntity(user);
        persist(entity);
        return UserMapper.toDomain(entity);
    }

    @Override
    public Optional<User> findByFirebaseUuid(String firebaseUuid) {
        return find("firebaseUuid", firebaseUuid)
                .firstResultOptional()
                .map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findUserById(UUID id) {
        return findByIdOptional(id)
                .map(UserMapper::toDomain);
    }

    @Override
    @Transactional
    public User update(User user) {
        UserEntity entity = findByIdOptional(user.getId())
                .orElseThrow();
        entity.setNombre(user.getNombre());
        entity.setApellido(user.getApellido());
        entity.setEmail(user.getEmail());
        entity.setDeleted(user.isDeleted());
        entity.setUpdatedAt(user.getUpdatedAt());
        persist(entity);
        return UserMapper.toDomain(entity);
    }
}

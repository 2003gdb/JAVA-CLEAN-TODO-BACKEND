package org.acme.domain.repository;

import org.acme.domain.models.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    User save(User user);
    Optional<User> findByFirebaseUuid(String firebaseUuid);
    Optional<User> findUserById(UUID id);
    User update(User user);
}

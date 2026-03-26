package org.acme.application.usecase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.domain.exception.UserNotFoundException;
import org.acme.domain.models.User;
import org.acme.domain.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@ApplicationScoped
public class DeleteUserUseCase {

    private final UserRepository userRepository;

    @Inject
    public DeleteUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User execute(UUID id) {
        User user = userRepository.findUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (user.isDeleted()) {
            throw new UserNotFoundException(id);
        }

        user.setDeleted(true);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.update(user);
    }
}

package org.acme.application.usecase;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.application.dto.RegisterUserDto;
import org.acme.domain.models.User;
import org.acme.domain.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@ApplicationScoped
public class RegisterUserUseCase {

    private final UserRepository userRepository;

    @Inject
    public RegisterUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User execute(RegisterUserDto dto) throws FirebaseAuthException {
        UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                .setEmail(dto.getEmail())
                .setPassword(dto.getPassword());

        UserRecord firebaseUser = FirebaseAuth.getInstance().createUser(request);

        User user = new User();
        user.setId(UUID.randomUUID());
        user.setFirebaseUuid(firebaseUser.getUid());
        user.setEmail(dto.getEmail());
        user.setNombre(dto.getNombre());
        user.setApellido(dto.getApellido());
        user.setDeleted(false);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
}

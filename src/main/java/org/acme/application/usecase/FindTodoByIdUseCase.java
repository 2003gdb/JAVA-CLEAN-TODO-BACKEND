package org.acme.application.usecase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.domain.exception.TodoNotFoundException;
import org.acme.domain.models.Todo;
import org.acme.domain.repository.TodoRepository;
import org.acme.infrastructure.security.AuthContext;

import java.util.UUID;

@ApplicationScoped
public class FindTodoByIdUseCase {

    private final TodoRepository todoRepository;
    private final AuthContext authContext;

    @Inject
    public FindTodoByIdUseCase(TodoRepository todoRepository, AuthContext authContext) {
        this.todoRepository = todoRepository;
        this.authContext = authContext;
    }

    public Todo execute(UUID id) {
        Todo todo = todoRepository.getById(id);

        if (!todo.getUserId().equals(authContext.getUser().getId())) {
            throw new TodoNotFoundException(id);
        }

        return todo;
    }
}

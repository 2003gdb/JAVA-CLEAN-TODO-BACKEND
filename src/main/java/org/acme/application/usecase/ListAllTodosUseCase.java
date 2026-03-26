package org.acme.application.usecase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.domain.models.Todo;
import org.acme.domain.repository.TodoRepository;
import org.acme.infrastructure.security.AuthContext;

import java.util.List;

@ApplicationScoped
public class ListAllTodosUseCase {

    private final TodoRepository todoRepository;
    private final AuthContext authContext;

    @Inject
    public ListAllTodosUseCase(TodoRepository todoRepository, AuthContext authContext) {
        this.todoRepository = todoRepository;
        this.authContext = authContext;
    }

    public List<Todo> execute() {
        return todoRepository.getAllByUserId(authContext.getUser().getId());
    }
}

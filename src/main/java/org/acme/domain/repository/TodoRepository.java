package org.acme.domain.repository;

import org.acme.domain.models.Todo;

import java.util.List;
import java.util.UUID;

public interface TodoRepository {
    Todo save(Todo todo);
    Todo getById(UUID id);
    List<Todo> getAll();
    List<Todo> getAllByUserId(UUID userId);
}

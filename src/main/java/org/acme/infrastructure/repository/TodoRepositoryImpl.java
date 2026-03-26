package org.acme.infrastructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.acme.domain.exception.TodoNotFoundException;
import org.acme.domain.models.Todo;
import org.acme.domain.repository.TodoRepository;
import org.acme.infrastructure.entities.TodoEntity;
import org.acme.infrastructure.mapper.TodoMapper;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class TodoRepositoryImpl implements TodoRepository, PanacheRepositoryBase<TodoEntity, UUID> {

    @Override
    @Transactional
    public Todo save(Todo todo) {
        TodoEntity entity= TodoMapper.toEntity(todo);
        persist(entity);
        return TodoMapper.toDomain(entity);
    }

    @Override
    public Todo getById(UUID id) {
        return findByIdOptional(id)
                .map(TodoMapper::toDomain)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Override
    public List<Todo> getAll() {
        return listAll().stream().map(TodoMapper::toDomain).toList();
    }

    @Override
    public List<Todo> getAllByUserId(UUID userId) {
        return find("userId", userId).stream().map(TodoMapper::toDomain).toList();
    }
}

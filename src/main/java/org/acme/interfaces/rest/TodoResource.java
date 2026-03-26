package org.acme.interfaces.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.application.dto.CreateTodoDto;
import org.acme.application.usecase.CreateTodoUseCase;
import org.acme.application.usecase.FindTodoByIdUseCase;
import org.acme.application.usecase.ListAllTodosUseCase;
import org.acme.domain.models.Todo;

import java.util.List;
import java.util.UUID;

@Path("/todos")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TodoResource {

    private final CreateTodoUseCase createTodoUseCase;
    private final FindTodoByIdUseCase findTodoByIdUseCase;
    private final ListAllTodosUseCase listAllTodosUseCase;

    @Inject
    public TodoResource(CreateTodoUseCase createTodoUseCase,
                        FindTodoByIdUseCase findTodoByIdUseCase,
                        ListAllTodosUseCase listAllTodosUseCase) {
        this.createTodoUseCase = createTodoUseCase;
        this.findTodoByIdUseCase = findTodoByIdUseCase;
        this.listAllTodosUseCase = listAllTodosUseCase;
    }

    @POST
    public Response createTodo(CreateTodoDto todoDto) {
        Todo todo= createTodoUseCase.execute(todoDto);
        return Response.ok(todo).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") UUID id) {
        Todo todo = findTodoByIdUseCase.execute(id);
        return Response.ok(todo).build();
    }

    @GET
    public Response listAll() {
        List<Todo> todos = listAllTodosUseCase.execute();
        return Response.ok(todos).build();
    }
}

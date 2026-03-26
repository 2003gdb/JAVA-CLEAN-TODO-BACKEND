package org.acme.interfaces.rest;

import com.google.firebase.auth.FirebaseAuthException;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.application.dto.RegisterUserDto;
import org.acme.application.dto.UpdateUserDto;
import org.acme.application.usecase.DeleteUserUseCase;
import org.acme.application.usecase.GetUserUseCase;
import org.acme.application.usecase.RegisterUserUseCase;
import org.acme.application.usecase.UpdateUserUseCase;
import org.acme.domain.models.User;

import java.util.Map;
import java.util.UUID;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    private final RegisterUserUseCase registerUserUseCase;
    private final GetUserUseCase getUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;

    @Inject
    public UserResource(RegisterUserUseCase registerUserUseCase,
                        GetUserUseCase getUserUseCase,
                        UpdateUserUseCase updateUserUseCase,
                        DeleteUserUseCase deleteUserUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.getUserUseCase = getUserUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
    }

    @POST
    public Response register(RegisterUserDto dto) {
        try {
            User user = registerUserUseCase.execute(dto);
            return Response.ok(user).build();
        } catch (FirebaseAuthException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", e.getMessage()))
                    .build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getUser(@PathParam("id") UUID id) {
        User user = getUserUseCase.execute(id);
        return Response.ok(user).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateUser(@PathParam("id") UUID id, UpdateUserDto dto) {
        User user = updateUserUseCase.execute(id, dto);
        return Response.ok(user).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteUser(@PathParam("id") UUID id) {
        User user = deleteUserUseCase.execute(id);
        return Response.ok(user).build();
    }
}

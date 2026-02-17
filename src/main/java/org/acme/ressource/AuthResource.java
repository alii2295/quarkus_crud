package org.acme.ressource;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.dto.LoginRequest;
import org.acme.dto.LoginResponse;
import org.acme.model.User;
import org.acme.service.AuthService;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;

    @POST
    @Path("/login")
    public Response login(LoginRequest request) {
        User user = authService.authenticate(request.username, request.password);

        if (user != null) {
            String token = authService.generateToken(user.username, user.role);
            return Response.ok(new LoginResponse(token, user.username, user.role)).build();
        }

        return Response.status(Response.Status.UNAUTHORIZED)
                .build();
    }

    @POST
    @Path("/register")
    public Response register(LoginRequest request) {
        // Par défaut, rôle "user"
        User user = authService.createUser(request.username, request.password, "user");
        return Response.ok(user).build();
    }
}
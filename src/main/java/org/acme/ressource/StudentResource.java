package org.acme.ressource;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.model.Student;
import org.acme.service.StudentService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/students")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StudentResource {

    @Inject
    StudentService service;

    @GET
    @RolesAllowed({"user", "admin"})
    public List<Student> getAll() {
        return service.getAll();
    }

    @GET
    @RolesAllowed({"user", "admin"})
    @Path("{id}")
    public Response getById(@PathParam("id") Long id) {
        return service.getById(id)
                .map(student -> Response.ok(student).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    // MODIFICATION: Retiré @Transactional d'ici (déplacé dans le service)
    @POST
    public Response create(Student student) {
        Student created = service.create(student);

        if (created == null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "mail existe deja");
            return Response
                    .status(Response.Status.CONFLICT)
                    .entity(errorResponse)
                    .build();
        }

        return Response
                .status(Response.Status.CREATED)
                .entity(created)
                .build();
    }

    @PUT
    @Path("{id}")
    public Response update(@PathParam("id") Long id, Student student) {
        if (service.update(id, student)) {
            return Response.ok(student).build();
        } else {
            // AMÉLIORATION: Message plus clair pour l'utilisateur
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "Étudiant non trouvé ou email déjà utilisé");
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(errorResponse)
                    .build();
        }
    }

    @DELETE
    @Path("{id}")
    public Response delete(@PathParam("id") Long id) {
        if (service.delete(id)) {
            return Response.noContent().build();
        } else {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "Étudiant non trouvé");
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(errorResponse)
                    .build();
        }
    }
}
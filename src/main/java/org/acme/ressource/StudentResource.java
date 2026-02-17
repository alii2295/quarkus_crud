package org.acme.ressource;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.model.Student;
import org.acme.service.StudentService;


import java.util.List;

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

    @POST
    public Student create(Student student) {
        return service.create(student);
    }

    @PUT
    @Path("{id}")
    public Response update(@PathParam("id") Long id, Student student) {
        if (service.update(id, student)) {
            return Response.ok(student).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @DELETE
    @Path("{id}")
    public Response delete(@PathParam("id") Long id) {
        if (service.delete(id)) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}

package org.acme.repository;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.model.Student;

@ApplicationScoped
public class StudentRepository implements PanacheRepository<Student> {
    // Ici on peut ajouter des méthodes custom si nécessaire
}


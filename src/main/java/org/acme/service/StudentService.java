package org.acme.service;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.acme.model.Student;
import org.acme.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class StudentService {

    @Inject
    StudentRepository repository;

    public List<Student> getAll() {
        return repository.listAll();
    }

    public Optional<Student> getById(Long id) {
        return Optional.ofNullable(repository.findById(id));
    }

    // AJOUT: @Transactional ici au lieu de la resource
    @Transactional
    public Student create(Student student) {
        // AJOUT: Vérification si l'email existe déjà
        Student existingStudent = repository.find("email", student.email).firstResult();
        if (existingStudent != null) {
            return null; // Email existe déjà
        }

        repository.persist(student);
        return student;
    }

    @Transactional
    public boolean update(Long id, Student student) {
        Student existing = repository.findById(id);
        if (existing == null) return false;

        // AJOUT: Vérification si le nouvel email existe déjà (pour un autre étudiant)
        if (!student.email.equals(existing.email)) {
            Student studentWithSameEmail = repository.find("email", student.email).firstResult();
            if (studentWithSameEmail != null && !studentWithSameEmail.id.equals(id)) {
                return false; // Email déjà utilisé par quelqu'un d'autre
            }
        }

        existing.name = student.name;
        existing.email = student.email;
        existing.age = student.age;

        repository.persist(existing);
        return true;
    }

    @Transactional
    public boolean delete(Long id) {
        return repository.deleteById(id);
    }
}
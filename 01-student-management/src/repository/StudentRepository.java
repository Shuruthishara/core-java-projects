package repository;

import java.util.Collection;

import model.Student;

public class StudentRepository {
    private final StudentStorage studentStorage;

    public StudentRepository(StudentStorage studentStorage) {
        this.studentStorage = studentStorage;
    }

    public void save(Student student) {
        studentStorage.save(student);
    }

    public Collection<Student> getAll() {
        return studentStorage.getAll();
    }

    public boolean existsByID(String ID) {
        return studentStorage.existsByID(ID);
    }

    public Student deleteByID(String ID) {
        return studentStorage.deleteByID(ID);
    }
}
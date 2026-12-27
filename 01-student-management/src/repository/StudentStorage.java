package repository;

import java.util.Collection;
import model.Student;

public interface StudentStorage {
    void save(Student student); 

    Collection<Student> getAll();

    boolean existsByID(String ID);

    Student deleteByID(String ID);
}

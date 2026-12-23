package repository;

import java.util.Collection;
import model.Student;

public interface StudentStorage {
    Collection<Student> loadStudentsFromStorage();
    void saveStudentsToStorage(Collection<Student> students)
}

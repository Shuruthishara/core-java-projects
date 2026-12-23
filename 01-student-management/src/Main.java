import repository.StudentStorage;
import repository.StudentFileStorage;
import repository.StudentRepository;
import service.StudentService;
import ui.*;

public class Main {
    public static void main(String[] args) {
        //This way of declaring here is called Dependency Injection / Constructor Injection.
        StudentStorage studentStorage = new StudentFileStorage();
        StudentRepository repository = new StudentRepository(studentStorage);
        StudentService studentService = new StudentService(repository);
        Menu menu = new Menu(studentService);

        menu.start();
        menu.close();
    }
}
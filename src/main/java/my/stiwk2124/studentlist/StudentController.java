package my.stiwk2124.studentlist;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @GetMapping("/students")
    public List<Student> getStudents() {
        return List.of(
                new Student(1, "John Doe", "johndoe@gmail.com"),
                new Student(2, "Jane Smith", "janesmith@gmail.com"),
                new Student(3, "Michael Johnson", "michaeljohnson@gmail.com"),
                new Student(4, "Emily Davis", "emilydavis@gmail.com"),
                new Student(5, "David Brown", "davidbrown@gmail.com")
        );
    }
}


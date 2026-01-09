package ma.xproce.videoservice.sevice;

import ma.xproce.videoservice.dao.entities.AcademicYear;
import ma.xproce.videoservice.dao.entities.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    
    List<Student> getAllStudents();

    List<Student> getStudentsByYear(AcademicYear year);

    Optional<Student> getStudentById(Integer id);

    Optional<Student> getStudentByEmail(String email);

    Student saveStudent(Student student);

    Student createStudent(Student student);

    Student createStudent(String name, String email, AcademicYear year);

    Student updateStudent(Student student);

    void deleteStudent(Integer id);

    boolean studentExistsByEmail(String email);
}

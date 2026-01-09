package ma.xproce.videoservice.sevice;

import ma.xproce.videoservice.dao.entities.AcademicYear;
import ma.xproce.videoservice.dao.entities.Student;
import ma.xproce.videoservice.dao.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentManager implements StudentService {
    
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> getStudentsByYear(AcademicYear year) {
        return studentRepository.findByYear(year);
    }

    @Override
    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    @Override
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    @Override
    public Student saveStudent(Student student) {
        // Si id est null → Création (ajout)
        if (student.getId() == null) {
            // Vérifier si l'email existe déjà
            if (studentRepository.existsByEmail(student.getEmail())) {
                throw new RuntimeException("Un étudiant avec cet email existe déjà");
            }
            return studentRepository.save(student);
        } 
        // Si id n'est pas null → Modification (update)
        else {
            if (!studentRepository.existsById(student.getId())) {
                throw new RuntimeException("Étudiant non trouvé avec l'ID: " + student.getId());
            }
            // Vérifier si l'email est unique (sauf pour l'étudiant actuel)
            Optional<Student> existingStudent = studentRepository.findByEmail(student.getEmail());
            if (existingStudent.isPresent() && !existingStudent.get().getId().equals(student.getId())) {
                throw new RuntimeException("Un autre étudiant avec cet email existe déjà");
            }
            return studentRepository.save(student);
        }
    }

    @Override
    public Student createStudent(Student student) {
        // Vérifier si l'email existe déjà
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Un étudiant avec cet email existe déjà");
        }
        return studentRepository.save(student);
    }

    @Override
    public Student createStudent(String name, String email, AcademicYear year) {
        if (studentRepository.existsByEmail(email)) {
            throw new RuntimeException("Un étudiant avec cet email existe déjà");
        }
        // Pour la création simple, on crée sans mot de passe (à définir lors de l'authentification)
        Student student = Student.builder()
                .fullName(name)
                .email(email)
                .password("") // Mot de passe temporaire vide
                .year(year)
                .build();
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Student student) {
        if (!studentRepository.existsById(student.getId())) {
            throw new RuntimeException("Étudiant non trouvé avec l'ID: " + student.getId());
        }
        // Vérifier si l'email est unique (sauf pour l'étudiant actuel)
        Optional<Student> existingStudent = studentRepository.findByEmail(student.getEmail());
        if (existingStudent.isPresent() && !existingStudent.get().getId().equals(student.getId())) {
            throw new RuntimeException("Un autre étudiant avec cet email existe déjà");
        }
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Integer id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Étudiant non trouvé avec l'ID: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public boolean studentExistsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }
}


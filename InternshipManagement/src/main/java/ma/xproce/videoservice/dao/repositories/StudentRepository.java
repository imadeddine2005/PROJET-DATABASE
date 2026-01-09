package ma.xproce.videoservice.dao.repositories;

import ma.xproce.videoservice.dao.entities.AcademicYear;
import ma.xproce.videoservice.dao.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByYear(AcademicYear year);

    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);
}


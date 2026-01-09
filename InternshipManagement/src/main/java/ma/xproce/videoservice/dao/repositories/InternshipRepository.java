package ma.xproce.videoservice.dao.repositories;

import ma.xproce.videoservice.dao.entities.Internship;
import ma.xproce.videoservice.dao.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Integer> {
    List<Internship> findByStudent(Student student);

    List<Internship> findByStudentId(Integer studentId);

    long countByStudentId(Integer studentId);
}


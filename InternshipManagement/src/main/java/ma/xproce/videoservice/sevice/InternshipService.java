package ma.xproce.videoservice.sevice;

import ma.xproce.videoservice.dao.entities.Internship;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InternshipService {
    
    List<Internship> getAllInternships();

    List<Internship> getInternshipsByStudentId(Integer studentId);

    Optional<Internship> getInternshipById(Integer id);

    Internship saveInternship(Internship internship);

    Internship createInternship(Internship internship);

    Internship createInternship(String company, String supervisor, 
                                LocalDate startDate, LocalDate endDate,
                                String subject, String email, String phone,
                                String reportFilePath, Integer studentId);

    Internship createInternship(String company, String supervisor, 
                                LocalDate startDate, LocalDate endDate,
                                String subject, String email, String phone,
                                String reportFilePath, Double note,
                                Integer studentId);

    Internship updateInternship(Internship internship);

    Internship updateInternshipNote(Integer id, Double note);

    Internship updateInternshipCompany(Integer id, String company);

    Internship updateInternship(Integer id, String company, Double note);

    void deleteInternship(Integer id);

    Internship approveAndGradeInternship(Integer id, Double note);

    Internship disapproveInternship(Integer id, String remarque);

    long countInternshipsByStudentId(Integer studentId);
}

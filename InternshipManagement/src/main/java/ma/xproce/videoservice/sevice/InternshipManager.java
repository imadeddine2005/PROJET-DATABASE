package ma.xproce.videoservice.sevice;

import ma.xproce.videoservice.dao.entities.Internship;
import ma.xproce.videoservice.dao.entities.InternshipStatus;
import ma.xproce.videoservice.dao.entities.Student;
import ma.xproce.videoservice.dao.repositories.InternshipRepository;
import ma.xproce.videoservice.dao.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class InternshipManager implements InternshipService {
    
    @Autowired
    private InternshipRepository internshipRepository;
    
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    @Override
    public List<Internship> getInternshipsByStudentId(Integer studentId) {
        return internshipRepository.findByStudentId(studentId);
    }

    @Override
    public Optional<Internship> getInternshipById(Integer id) {
        return internshipRepository.findById(id);
    }

    @Override
    public Internship saveInternship(Internship internship) {
        // Si id est null → Création (ajout)
        if (internship.getId() == null) {
            // Vérifier que l'étudiant existe
            if (internship.getStudent() == null || internship.getStudent().getId() == null) {
                throw new RuntimeException("L'étudiant doit être spécifié");
            }
            if (!studentRepository.existsById(internship.getStudent().getId())) {
                throw new RuntimeException("Étudiant non trouvé avec l'ID: " + internship.getStudent().getId());
            }
            return internshipRepository.save(internship);
        } 
        // Si id n'est pas null → Modification (update)
        else {
            if (!internshipRepository.existsById(internship.getId())) {
                throw new RuntimeException("Stage non trouvé avec l'ID: " + internship.getId());
            }
            // Vérifier que l'étudiant existe si modifié
            if (internship.getStudent() != null && internship.getStudent().getId() != null) {
                if (!studentRepository.existsById(internship.getStudent().getId())) {
                    throw new RuntimeException("Étudiant non trouvé avec l'ID: " + internship.getStudent().getId());
                }
            }
            return internshipRepository.save(internship);
        }
    }

    @Override
    public Internship createInternship(Internship internship) {
        // Vérifier que l'étudiant existe
        if (internship.getStudent() == null || internship.getStudent().getId() == null) {
            throw new RuntimeException("L'étudiant doit être spécifié");
        }
        if (!studentRepository.existsById(internship.getStudent().getId())) {
            throw new RuntimeException("Étudiant non trouvé avec l'ID: " + internship.getStudent().getId());
        }
        return internshipRepository.save(internship);
    }

    @Override
    public Internship createInternship(String company, String supervisor, 
                                       LocalDate startDate, LocalDate endDate,
                                       String subject, String email, String phone,
                                       String reportFilePath, Integer studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'ID: " + studentId));
        
        // Créer le stage avec rapport mais sans note (note sera ajoutée par le professeur plus tard)
        Internship internship = new Internship(company, supervisor, startDate, endDate,
                subject, email, phone, reportFilePath, null, student);
        return internshipRepository.save(internship);
    }

    @Override
    public Internship createInternship(String company, String supervisor, 
                                       LocalDate startDate, LocalDate endDate,
                                       String subject, String email, String phone,
                                       String reportFilePath, Double note,
                                       Integer studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'ID: " + studentId));
        
        Internship internship = new Internship(company, supervisor, startDate, endDate,
                subject, email, phone, reportFilePath, note, student);
        return internshipRepository.save(internship);
    }

    @Override
    public Internship updateInternship(Internship internship) {
        if (!internshipRepository.existsById(internship.getId())) {
            throw new RuntimeException("Stage non trouvé avec l'ID: " + internship.getId());
        }
        return internshipRepository.save(internship);
    }

    @Override
    public Internship updateInternshipNote(Integer id, Double note) {
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stage non trouvé avec l'ID: " + id));
        internship.setNote(note);
        return internshipRepository.save(internship);
    }

    @Override
    public Internship updateInternshipCompany(Integer id, String company) {
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stage non trouvé avec l'ID: " + id));
        internship.setCompany(company);
        return internshipRepository.save(internship);
    }

    @Override
    public Internship updateInternship(Integer id, String company, Double note) {
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stage non trouvé avec l'ID: " + id));
        if (company != null) {
            internship.setCompany(company);
        }
        if (note != null) {
            internship.setNote(note);
        }
        return internshipRepository.save(internship);
    }

    @Override
    public void deleteInternship(Integer id) {
        if (!internshipRepository.existsById(id)) {
            throw new RuntimeException("Stage non trouvé avec l'ID: " + id);
        }
        internshipRepository.deleteById(id);
    }

    @Override
    public Internship approveAndGradeInternship(Integer id, Double note) {
        // Valider la note
        if (note == null || note < 0 || note > 100) {
            throw new RuntimeException("La note doit être entre 0 et 100");
        }
        
        // Récupérer le stage
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stage non trouvé avec l'ID: " + id));
        
        // Attribuer la note et approuver
        internship.setNote(note);
        internship.setStatus(InternshipStatus.APPROUVE);
        internship.setRemarque(null); // Effacer les anciennes remarques
        
        return internshipRepository.save(internship);
    }

    @Override
    public Internship disapproveInternship(Integer id, String remarque) {
        // Valider la remarque
        if (remarque == null || remarque.trim().isEmpty()) {
            throw new RuntimeException("La remarque est obligatoire pour désapprouver un stage");
        }
        
        // Récupérer le stage
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stage non trouvé avec l'ID: " + id));
        
        // Désapprouver et enregistrer la remarque
        internship.setStatus(InternshipStatus.DESAPPROUVE);
        internship.setRemarque(remarque);
        internship.setNote(null); // Retirer la note si présente
        
        return internshipRepository.save(internship);
    }

    @Override
    public long countInternshipsByStudentId(Integer studentId) {
        return internshipRepository.countByStudentId(studentId);
    }
}


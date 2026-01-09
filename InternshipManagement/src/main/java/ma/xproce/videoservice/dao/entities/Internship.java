package ma.xproce.videoservice.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "internships")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Internship {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String company;

    @Column(nullable = false)
    private String supervisor;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(length = 2000)
    private String subject;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column
    private String reportFilePath;

    @Column
    private Double note;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InternshipStatus status = InternshipStatus.EN_ATTENTE;

    @Column(length = 1000)
    private String remarque;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    public Internship(String company, String supervisor, LocalDate startDate, LocalDate endDate,
                     String subject, String email, String phone, Student student) {
        this.company = company;
        this.supervisor = supervisor;
        this.startDate = startDate;
        this.endDate = endDate;
        this.subject = subject;
        this.email = email;
        this.phone = phone;
        this.student = student;
    }

    public Internship(String company, String supervisor, LocalDate startDate, LocalDate endDate,
                     String subject, String email, String phone,
                     String reportFilePath, Double note, Student student) {
        this.company = company;
        this.supervisor = supervisor;
        this.startDate = startDate;
        this.endDate = endDate;
        this.subject = subject;
        this.email = email;
        this.phone = phone;
        this.reportFilePath = reportFilePath;
        this.note = note;
        this.student = student;
    }
}


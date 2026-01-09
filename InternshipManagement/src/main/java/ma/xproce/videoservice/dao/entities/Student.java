package ma.xproce.videoservice.dao.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("STUDENT")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Student extends User {
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)  // Obligatoire - les professeurs doivent pouvoir filtrer par année
    private AcademicYear year;

    @JsonIgnore
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Internship> internships = new ArrayList<>();

    public Student(String fullName, String email, String password, AcademicYear year) {
        super();
        this.setFullName(fullName);
        this.setEmail(email);
        this.setPassword(password);
        this.year = year;
        this.internships = new ArrayList<>();
    }

    public int getStageCount() {
        return internships != null ? internships.size() : 0;
    }
    
    @Override
    public Role getUserRole() {
        return Role.STUDENT;
    }
    
    public String getName() {
        return getFullName();
    }
    
    public void setName(String name) {
        setFullName(name);
    }
}


package ma.xproce.videoservice.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@DiscriminatorValue("PROFESSOR")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Professor extends User {
    
    @Column(length = 100)
    private String department;  // Département du professeur (optionnel)
    
    @Column(length = 50)
    private String specialization;  // Spécialisation (optionnel)

    public Professor(String fullName, String email, String password) {
        super();
        this.setFullName(fullName);
        this.setEmail(email);
        this.setPassword(password);
    }
    
    @Override
    public Role getUserRole() {
        return Role.PROFESSOR;
    }
}

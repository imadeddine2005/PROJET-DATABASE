package ma.xproce.videoservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserDto {
    private String email;
    private String password;
    private String fullName;
    private String role; // "STUDENT" or "PROFESSOR"
    private String year; // Année académique pour les étudiants (obligatoire si role=STUDENT)
}


package ma.xproce.videoservice.sevice;

import lombok.AllArgsConstructor;
import ma.xproce.videoservice.dao.entities.AcademicYear;
import ma.xproce.videoservice.dao.entities.Professor;
import ma.xproce.videoservice.dao.entities.Role;
import ma.xproce.videoservice.dao.entities.Student;
import ma.xproce.videoservice.dao.entities.User;
import ma.xproce.videoservice.dao.repositories.UserRepository;
import ma.xproce.videoservice.dto.LoginUserDto;
import ma.xproce.videoservice.dto.RegisterUserDto;
import ma.xproce.videoservice.security.CustomUser;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public CustomUser signup(RegisterUserDto input) {
        if (userRepository.existsByEmail(input.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Valider que le year est fourni
        if (input.getYear() == null || input.getYear().trim().isEmpty()) {
            throw new RuntimeException("L'année académique est obligatoire");
        }
        
        AcademicYear academicYear;
        try {
            academicYear = AcademicYear.valueOf(input.getYear().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Année académique invalide: " + input.getYear());
        }
        
        String encodedPassword = passwordEncoder.encode(input.getPassword());
        
        // Toujours créer un Student par défaut
        User user = Student.builder()
                .email(input.getEmail())
                .password(encodedPassword)
                .fullName(input.getFullName())
                .year(academicYear)
                .build();

        user = userRepository.save(user);
        return CustomUser.builder().user(user).build();
    }

    public CustomUser authenticate(LoginUserDto input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        User user = userRepository.findByEmail(input.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return CustomUser.builder().user(user).build();
    }
}



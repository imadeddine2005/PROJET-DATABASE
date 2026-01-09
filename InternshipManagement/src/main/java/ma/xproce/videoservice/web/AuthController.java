package ma.xproce.videoservice.web;

import lombok.AllArgsConstructor;
import ma.xproce.videoservice.dto.LoginResponse;
import ma.xproce.videoservice.dto.LoginUserDto;
import ma.xproce.videoservice.dto.RegisterUserDto;
import ma.xproce.videoservice.security.CustomUser;
import ma.xproce.videoservice.security.JwtService;
import ma.xproce.videoservice.sevice.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<CustomUser> register(@RequestBody RegisterUserDto registerUserDto) {
        CustomUser registeredUser = authenticationService.signup(registerUserDto);
        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDto loginUserDto) {
        CustomUser authenticatedUser = authenticationService.authenticate(loginUserDto);
        String jwtToken = jwtService.generateToken(authenticatedUser);
        LoginResponse loginResponse = LoginResponse.builder()
                .token(jwtToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();
        return ResponseEntity.ok(loginResponse);
    }
}


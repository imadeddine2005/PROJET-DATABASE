package ma.xproce.videoservice.web;

import lombok.AllArgsConstructor;
import ma.xproce.videoservice.security.CustomUser;
import ma.xproce.videoservice.sevice.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<CustomUser> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUser currentUser = (CustomUser) authentication.getPrincipal();
        return ResponseEntity.ok(currentUser);
    }

    @GetMapping
    public ResponseEntity<List<CustomUser>> allUsers() {
        List<CustomUser> users = userService.allUsers();
        return ResponseEntity.ok(users);
    }
}


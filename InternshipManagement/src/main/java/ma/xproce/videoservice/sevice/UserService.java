package ma.xproce.videoservice.sevice;

import lombok.AllArgsConstructor;
import ma.xproce.videoservice.dao.entities.User;
import ma.xproce.videoservice.dao.repositories.UserRepository;
import ma.xproce.videoservice.security.CustomUser;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<CustomUser> allUsers() {
        List<CustomUser> users = userRepository.findAll()
                .stream()
                .map(user -> CustomUser.builder()
                        .user(user)
                        .build())
                .collect(Collectors.toList());
        return users;
    }
}


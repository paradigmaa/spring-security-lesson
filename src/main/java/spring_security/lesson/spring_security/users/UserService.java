package spring_security.lesson.spring_security.users;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(@Valid RegistrationRequest registrationRequest) {
        UserEntity newUser = new UserEntity(registrationRequest);
        var saved = userRepository.save(newUser);
        return new User(
                saved.getId(),
                saved.getLogin(),
                UserRole.valueOf(saved.getRole()));
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll().stream().toList();
    }
}

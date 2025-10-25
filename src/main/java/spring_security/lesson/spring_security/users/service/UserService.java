package spring_security.lesson.spring_security.users.service;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import spring_security.lesson.spring_security.users.requestAndResponse.RegistrationRequest;
import spring_security.lesson.spring_security.users.requestAndResponse.User;
import spring_security.lesson.spring_security.users.repository.UserRepository;
import spring_security.lesson.spring_security.users.requestAndResponse.UserRole;
import spring_security.lesson.spring_security.users.entity.UserEntity;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(@Valid RegistrationRequest registrationRequest) {
        var hashedPass = passwordEncoder.encode(registrationRequest.password());
        UserEntity newUser = new UserEntity(null, registrationRequest.login(), hashedPass,UserRole.USER.name());
        var saved = userRepository.save(newUser);
        return new User(
                saved.getId(),
                saved.getLogin(),
                UserRole.valueOf(saved.getRole()));
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll().stream().toList();
    }

    public User findByLogin(String login) {
        UserEntity user = userRepository.findByLogin(login).orElseThrow(
                () -> new NoSuchElementException("Нет сущности"));

        return new User(
                user.getId(),
                user.getLogin(),
                UserRole.valueOf(user.getRole())
        );
    }
}

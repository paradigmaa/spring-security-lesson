package spring_security.lesson.spring_security.users.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import spring_security.lesson.spring_security.security.jwt.JwtAuthenticationService;
import spring_security.lesson.spring_security.security.jwt.JwtTokenResponse;
import spring_security.lesson.spring_security.users.dto.UserDto;
import spring_security.lesson.spring_security.users.entity.UserEntity;
import spring_security.lesson.spring_security.users.requestAndResponse.RegistrationRequest;
import spring_security.lesson.spring_security.users.requestAndResponse.SignInRequest;
import spring_security.lesson.spring_security.users.service.UserService;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    private final JwtAuthenticationService jwtAuthenticationService;

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    public UserController(UserService userService, JwtAuthenticationService jwtAuthenticationService) {
        this.userService = userService;
        this.jwtAuthenticationService = jwtAuthenticationService;
    }

    @PostMapping("/users")
    public ResponseEntity<UserDto> createUser(@RequestBody
                                              @Valid RegistrationRequest registrationRequest) {
        log.info("Запрос на регистрацию пользователя:{}", registrationRequest.login());
        var user = userService.registerUser(registrationRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new UserDto(user.id(), user.login()));
    }

    @GetMapping("/users")
    public List<UserEntity> getAll() {
        return userService.getAllUsers();
    }

    @PostMapping("/auth")
    public ResponseEntity<JwtTokenResponse> authenticate(
            @RequestBody @Valid SignInRequest signInRequest
    ){
        var token = jwtAuthenticationService.authenticateUser(signInRequest);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new JwtTokenResponse(token));
    }
}

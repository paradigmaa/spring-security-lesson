package spring_security.lesson.spring_security.users.requestAndResponse;

import jakarta.validation.constraints.NotBlank;

public record SignInRequest(
        @NotBlank
        String login,

        @NotBlank
        String password
) {
}

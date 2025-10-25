package spring_security.lesson.spring_security.users.requestAndResponse;

public record User(
        Integer id,

        String login,

        UserRole role


) {
}

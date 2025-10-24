package spring_security.lesson.spring_security.users;

public record User(
        Integer id,

        String login,

        UserRole role


) {
}

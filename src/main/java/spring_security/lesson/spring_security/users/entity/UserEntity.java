package spring_security.lesson.spring_security.users.entity;

import jakarta.persistence.*;
import spring_security.lesson.spring_security.users.requestAndResponse.RegistrationRequest;
import spring_security.lesson.spring_security.users.requestAndResponse.UserRole;

@Entity
@Table(name = "users")
public class UserEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String login;

    private String password;

    private String role;

    public UserEntity() {
    }



    public UserEntity(Integer id, String login, String password, String role) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.role = role;
    }

    public UserEntity(RegistrationRequest registrationRequest) {
        this.login = registrationRequest.login();
        this.password = registrationRequest.password();
        this.role = UserRole.USER.name();
    }

    public Integer getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }
}
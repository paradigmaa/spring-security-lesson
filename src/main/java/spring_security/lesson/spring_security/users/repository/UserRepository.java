package spring_security.lesson.spring_security.users.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_security.lesson.spring_security.users.entity.UserEntity;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

    Optional<UserEntity> findByLogin(String login);
}

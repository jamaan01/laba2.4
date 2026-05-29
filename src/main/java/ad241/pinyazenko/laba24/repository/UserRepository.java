package ad241.pinyazenko.laba24.repository;

import ad241.pinyazenko.laba24.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
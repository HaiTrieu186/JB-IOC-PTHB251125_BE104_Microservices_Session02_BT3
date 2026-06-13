package re.edu.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.edu.userservice.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}

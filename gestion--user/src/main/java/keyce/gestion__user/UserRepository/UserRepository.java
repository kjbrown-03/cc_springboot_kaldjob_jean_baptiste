package keyce.gestion__user.UserRepository;

import keyce.gestion__user.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}

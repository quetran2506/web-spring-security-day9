package vn.edu.hcmute.day9.example1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.hcmute.day9.example1.domain.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}

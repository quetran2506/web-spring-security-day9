package vn.edu.hcmute.day9.example3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.hcmute.day9.example3.domain.OtpToken;
import java.util.Optional;

public interface OtpTokenRepository extends JpaRepository<OtpToken, Long> {
    Optional<OtpToken> findTopByEmailAndTypeAndUsedFalseOrderByCreatedAtDesc(String email, String type);
    void deleteByEmailAndType(String email, String type);
}

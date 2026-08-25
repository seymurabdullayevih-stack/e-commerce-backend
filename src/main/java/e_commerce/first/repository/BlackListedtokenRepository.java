package e_commerce.first.repository;

import e_commerce.first.model.BlacklistedToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlackListedtokenRepository extends JpaRepository<BlacklistedToken,Long> {

    boolean existsByToken(String token);
}

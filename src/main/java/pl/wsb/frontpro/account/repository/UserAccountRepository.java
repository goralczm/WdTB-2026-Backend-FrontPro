package pl.wsb.frontpro.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.frontpro.account.domain.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}

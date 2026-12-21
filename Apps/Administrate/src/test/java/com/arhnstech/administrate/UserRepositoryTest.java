package com.arhnstech.administrate;

import com.arhnstech.administrate.identity.Role;
import com.arhnstech.administrate.identity.UserAccount;
import com.arhnstech.administrate.identity.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@Import(TestcontainersConfiguration.class)
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
public class UserRepositoryTest {
    @Autowired
    private TestEntityManager tem;

    @Autowired
    private UserRepository userRepository;

    @Test
    void dbDenyDupeEmail (){
        UserAccount example = UserAccount.create("abc@gmail.com","pass", Role.ADMIN);

        tem.persistAndFlush(example);
        tem.clear();

        UserAccount duplicate = UserAccount.create("abc@gmail.com","pass", Role.ADMIN);

        assertThatThrownBy(() -> userRepository.saveAndFlush(duplicate))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}

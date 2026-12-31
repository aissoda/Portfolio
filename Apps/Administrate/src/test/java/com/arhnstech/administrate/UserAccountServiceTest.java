package com.arhnstech.administrate;

import com.arhnstech.administrate.identity.domain.Role;
import com.arhnstech.administrate.identity.domain.UserAccount;
import com.arhnstech.administrate.identity.domain.UserStatus;
import com.arhnstech.administrate.identity.persistence.UserRepository;
import com.arhnstech.administrate.identity.service.UserAccountService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserAccountServiceTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserAccountService uac;

    @Test
    void rejectDuplicateEmail(){
        when(userRepository.existsByEmail("abc@abc.com")).thenReturn(true);

        assertThatThrownBy(() -> uac.createAccount("ABC@abc.com","password", Role.ADMIN))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Email already exist, use another email!");

        verify(userRepository)
                .existsByEmail("abc@abc.com");

        verify(passwordEncoder,never())
                .encode(anyString());

        verify(userRepository, never())
                .save(any(UserAccount.class));
    }

    // when email available flow
    @Test
    void accountCreationSuccessful(){
        when(userRepository.existsByEmail("admin@gmail.com")).thenReturn(false);
        when(passwordEncoder.encode("password")).thenReturn("encoded");
        when(userRepository.save(any(UserAccount.class))).thenAnswer(invocation -> invocation.getArguments()[0]);

        UserAccount add = uac.createAccount("admin@gmail.com","password",Role.ADMIN);

        ArgumentCaptor<UserAccount> accountCaptor = ArgumentCaptor.forClass(UserAccount.class);

        verify(userRepository)
                .existsByEmail("admin@gmail.com");
        verify(passwordEncoder)
                .encode("password");
        verify(userRepository)
                .save(accountCaptor.capture());

        UserAccount savedAccount = accountCaptor.getValue();

        assertThat(savedAccount.getEmail())
                .isEqualTo("admin@gmail.com");

        assertThat(savedAccount.getPasswordHash())
                .isEqualTo("encoded");

        assertThat(savedAccount.getRole())
                .isEqualTo(Role.ADMIN);

        assertThat(savedAccount.getStatus())
                .isEqualTo(UserStatus.ACTIVE);

        assertThat(add)
                .isSameAs(savedAccount);
    }
}

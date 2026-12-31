package com.arhnstech.administrate.identity.service;

import com.arhnstech.administrate.identity.UserUtil;
import com.arhnstech.administrate.identity.domain.Role;
import com.arhnstech.administrate.identity.domain.UserAccount;
import com.arhnstech.administrate.identity.persistence.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;


@Service
@Transactional
public class UserAccountService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserAccountService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserAccount createAccount (String email, String rawPassword, Role role){
        checkDuplicateEmail(email);

        String processedEmail = UserUtil.normalizeEmail(email);

        String passwordHash = passwordEncoder.encode(rawPassword);

        UserAccount newAccount = UserAccount.create(processedEmail,passwordHash,role);

        return userRepository.save(newAccount);
    }

    public void checkDuplicateEmail(String emailInput){

        if ( userRepository.existsByEmail(UserUtil.normalizeEmail(emailInput))){
            throw new IllegalArgumentException("Email already exist, use another email!");
        }
    }

    public void loginSuccess(UUID userId, Instant loginTime){
        UserAccount account = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalStateException("User account not found"));

        account.recordLogin(loginTime);
    }

}

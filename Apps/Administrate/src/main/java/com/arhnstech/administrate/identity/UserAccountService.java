package com.arhnstech.administrate.identity;

import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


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

}

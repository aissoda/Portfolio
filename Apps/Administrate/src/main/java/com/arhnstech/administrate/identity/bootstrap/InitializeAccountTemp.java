package com.arhnstech.administrate.identity.bootstrap;

import com.arhnstech.administrate.identity.service.UserAccountService;
import com.arhnstech.administrate.identity.UserUtil;
import com.arhnstech.administrate.identity.domain.Role;
import com.arhnstech.administrate.identity.persistence.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@ConditionalOnProperty(
        name = "app.bootstrap.enabled",
        havingValue = "true"
)
public class InitializeAccountTemp implements ApplicationRunner {
    private final UserAccountService accountService;
    private final UserRepository repository;
    private final String email;
    private final String password;

    // look
    public InitializeAccountTemp(UserAccountService uac, UserRepository repo, @Value("${app.admin.email}") String email, @Value("${app.admin.password}") String Password){
        this.accountService= uac;
        this.repository=repo;
        this.email=email;
        this.password=Password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (email.isBlank() || password.isBlank()){
            throw new IllegalStateException("Admin credentials are required");
        }

        String processedMail = UserUtil.normalizeEmail(email);

        if(repository.existsByEmail(processedMail)){
           return;
        }
        accountService.createAccount(processedMail,password, Role.ADMIN);
    }
}

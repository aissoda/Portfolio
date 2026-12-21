package com.arhnstech.administrate.identity;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public DatabaseUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        String processedEmail = email.strip().toLowerCase(Locale.ROOT);

        UserAccount account = userRepository.findByEmail(processedEmail).orElseThrow(this::userNotFound);

        return new UserPrincipal(account);
    }

    private UsernameNotFoundException userNotFound() {
        return new UsernameNotFoundException(
                "Invalid login credentials"
        );
    }
}

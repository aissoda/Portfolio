package com.arhnstech.administrate.identity.security;

import com.arhnstech.administrate.identity.UserUtil;
import com.arhnstech.administrate.identity.persistence.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public DatabaseUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        String processedEmail;

        try{
            processedEmail = UserUtil.normalizeEmail(email);
        } catch(IllegalArgumentException ex){
            throw userNotFound();
        }

        return userRepository.findByEmail(processedEmail)
                .map(UserPrincipal::new)
                .orElseThrow(this::userNotFound);
    }

    private UsernameNotFoundException userNotFound() {
        return new UsernameNotFoundException(
                "Invalid login credentials"
        );
    }
}

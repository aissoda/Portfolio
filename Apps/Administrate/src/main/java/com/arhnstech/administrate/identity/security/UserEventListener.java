package com.arhnstech.administrate.identity.security;

import com.arhnstech.administrate.identity.service.UserAccountService;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class UserEventListener {
    private final UserAccountService userAccountService;

    public UserEventListener(UserAccountService uac){
        this.userAccountService = uac;
    }

    @EventListener
    public void onAuthSuccess(AuthenticationSuccessEvent event){
        Object principal = event.getAuthentication().getPrincipal();

        if(principal instanceof  UserPrincipal user){
            userAccountService.loginSuccess(user.getId(), Instant.now());
        }
    }
}

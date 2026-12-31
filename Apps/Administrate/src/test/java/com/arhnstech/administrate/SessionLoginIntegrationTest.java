package com.arhnstech.administrate;

import com.arhnstech.administrate.identity.domain.Role;
import com.arhnstech.administrate.identity.domain.UserAccount;
import com.arhnstech.administrate.identity.service.UserAccountService;
import com.arhnstech.administrate.identity.persistence.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

import static org.springframework.security.test.web.servlet
        .request.SecurityMockMvcRequestBuilders.formLogin;

import static org.springframework.security.test.web.servlet
        .request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.security.test.web.servlet
        .response.SecurityMockMvcResultMatchers.*;

import static org.springframework.test.web.servlet
        .request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet
        .result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
public class SessionLoginIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserAccountService accountService;

    @Autowired
    private UserRepository userRepository;

    private String email;
    private String password;

    @BeforeEach
    void setUp(){
        email = UUID.randomUUID() + "@example.com";
        password = UUID.randomUUID().toString();

        accountService.createAccount(email,password, Role.ADMIN);
    }

    // Anonymous access (denied)
//    @Test
//    void anonUserNoAccessDashboard() throws Exception{
//        mockMvc.perform(get("/dashboard"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrlPattern("**/login"))
//                .andExpect(unauthenticated());
//    }

    // Success login
    @Test
    void validCredAuthenticateUser() throws Exception {

        mockMvc.perform( formLogin().user(email).password(password))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/dashboard"))
                .andExpect(authenticated().withUsername(email));

    }

    // Wrong credential
//    @Test
//    void wrongPasswordRejectLogin () throws Exception {
//
//        mockMvc.perform(formLogin().user(email).password(password))
//                .andExpect(redirectedUrl("/dashboard"))
//                .andExpect(unauthenticated());
//    }

    // Session persistence and logout
    @Test
    void sessionPersistUntilLogout() throws Exception{
        MvcResult result = mockMvc.perform( formLogin().user(email).password(password))
                .andExpect(authenticated())
                .andReturn();

        MockHttpSession session = (MockHttpSession) result.getRequest().getSession(false);

        assertThat(session).isNotNull();

        //nav to dashboard within session
        mockMvc.perform( get("/dashboard").session(session))
                .andExpect(status().isOk())
                .andExpect(authenticated().withUsername(email))
                .andExpect(model().attribute("email",email));

        // simulate browser refresh
        mockMvc.perform(get("/dashboard").session(session))
                .andExpect(status().isOk())
                .andExpect(authenticated().withUsername(email));

        //logout
        mockMvc.perform(post("/logout")
                .session(session)
                .with(csrf()))
                .andExpect(redirectedUrl("/login?logout"))
                .andExpect(unauthenticated());

        assertThat(session.isInvalid()).isTrue();

    }

    //last login persistence
    @Test
    void successLoginRecordsTimestamp()throws Exception {
        UserAccount before = userRepository.findByEmail(email).orElseThrow();

        assertThat(before.getLastLoginDate()).isNull();;

        mockMvc.perform(formLogin().user(email).password(password))
                .andExpect(authenticated());

        UserAccount after = userRepository.findByEmail(email).orElseThrow();

        assertThat(after.getLastLoginDate()).isNotNull();

    }
}

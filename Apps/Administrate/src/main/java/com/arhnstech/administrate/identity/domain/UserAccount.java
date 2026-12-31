package com.arhnstech.administrate.identity.domain;

import com.arhnstech.administrate.identity.UserUtil;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;


@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_users_email",columnNames = "email")
        }
)
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Email
    @Column(nullable = false, length = 254)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private Role role = Role.USER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private UserStatus status = UserStatus.ACTIVE;

    @Column(nullable = false,updatable = false)
    private Instant createdDate;

    @Column(nullable = false)
    private Instant modifiedDate;

    private Instant lastLoginDate;

    @Version
    private long version;

    protected UserAccount(){
    }

    private UserAccount(String email, String passwordHash,Role role){
        this.email = UserUtil.normalizeEmail(email);
        this.passwordHash = Objects.requireNonNull(passwordHash);
        this.role =  Objects.requireNonNull(role);
    }

    public static UserAccount create(String email, String passwordHash, Role role){
        return new UserAccount(email, passwordHash, role);
    }

    @PrePersist
    private void onCreate(){
        Instant now = Instant.now();
        if(createdDate == null){
            createdDate = now;
        }
        modifiedDate = now;
    }

    @PreUpdate
    private void onUpdate(){
        modifiedDate = Instant.now();
    }

    public void deactivateAccount(){
        this.status = UserStatus.INACTIVE;
    }

    public void disableAccount(){
        this.status = UserStatus.DISABLED;
    }

    public void recordLogin(Instant loginTime){
        this.lastLoginDate = Objects.requireNonNull(loginTime);
    }

    public void changePass(String passwordHash){
        this.passwordHash = Objects.requireNonNull(passwordHash);
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public Instant getModifiedDate() {
        return modifiedDate;
    }

    public Instant getLastLoginDate() {
        return lastLoginDate;
    }

    public long getVersion() {
        return version;
    }


}

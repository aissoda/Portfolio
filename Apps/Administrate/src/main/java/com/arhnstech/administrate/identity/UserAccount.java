package com.arhnstech.administrate.identity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;


@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_users_email",columnNames = "email"),
                @UniqueConstraint(name = "uk_users_username",columnNames = "username")
        }
)
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 254)
    private String email;

    @Column(nullable = false,length = 100)
    private String username;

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

}

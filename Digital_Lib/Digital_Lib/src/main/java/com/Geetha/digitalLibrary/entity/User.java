package com.Geetha.digitalLibrary.entity;

import com.Geetha.digitalLibrary.enums.Role;
import com.Geetha.digitalLibrary.enums.SubscriptionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Email(message = "Email must be a well-formed email address")
    @NotBlank(message = "Email is required")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    // Keep nullable = true for now to avoid migration errors
    @NotBlank(message = "must be given")
    @Column(nullable = false) // now non-nullable
    private String password;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(name = "subscription_type", nullable = false)
    private SubscriptionType subscriptionType = SubscriptionType.NOT_SUBSCRIBED;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;
}

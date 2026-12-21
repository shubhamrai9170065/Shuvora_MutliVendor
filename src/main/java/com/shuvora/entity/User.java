
package com.shuvora.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.shuvora.domain.User_Roles;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false)
    private String password;

    @Column(unique = true, nullable = false)
    private String email;

    private String firstName;

    private String lastName;

    private String mobileNumber;

    @Enumerated(EnumType.STRING)
    private User_Roles role = User_Roles.ROLE_CUSTOMER;

    @OneToMany(
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JoinColumn(name = "user_id")
    private Set<Address> addresses = new HashSet<>();

    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Cart cart;

    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private WishList wishList;

    @ManyToMany
    @JoinTable(
            name = "user_used_coupons",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "coupon_id")
    )
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Set<Coupon> usedCoupons = new HashSet<>();

    @OneToOne(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JsonIgnore
    private VerificationCode verificationCode;
}


package com.shuvora.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.shuvora.domain.AccountStatus;
import com.shuvora.domain.User_Roles;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sellers")
@Getter
@Setter
@NoArgsConstructor
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sellerId;

    private String sellerName;

    private String mobile;

    @Column(unique = true, nullable = false)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false)
    private String password;

    @JsonIgnore
    @Embedded
    private BusinessDetails businessDetails = new BusinessDetails();

    @JsonIgnore
    @Embedded
    private BankDetails bankDetails = new BankDetails();

    @JsonIgnore
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pickup_address_id")
    private Address pickupAddress = new Address();

    private String GSTIN;

    @Enumerated(EnumType.STRING)
    private User_Roles role = User_Roles.ROLE_SELLER;

    private boolean emailVerified = false;

    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus =
            AccountStatus.PENDING_VERIFICATION;

    @OneToOne(
            mappedBy = "seller",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JsonIgnore
    private VerificationCode verificationCode;


}

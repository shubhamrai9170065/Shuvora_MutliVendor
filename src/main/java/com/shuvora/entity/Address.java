package com.shuvora.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "addresses")
@Getter
@Setter
@NoArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    private String name;

    private String locality;

    @Column(nullable = false)
    private String address;  // Missing field: FIX

    @Column(nullable = false)
    private String landmark;

    private String city;
    private String state;
    private String pinCode;
    private String mobileNumber;
}
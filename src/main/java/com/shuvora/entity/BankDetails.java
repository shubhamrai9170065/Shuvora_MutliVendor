
package com.shuvora.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class BankDetails {
    private String accountHolderName;
    private String accountNumber;
    private String ifscCode;
}

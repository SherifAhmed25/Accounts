package com.eazybytes.accounts.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AccountsDto {
    @NotEmpty(message = "AccountNumber cant be null")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "accountNumber must be 10 digits")
    private Long accountNumber;

    @NotEmpty(message = "accountType cant be null")
    private String accountType;

    @NotEmpty(message = "branchAddress cant be null")
    private String branchAddress;
}

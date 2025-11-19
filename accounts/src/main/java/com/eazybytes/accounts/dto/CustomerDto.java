package com.eazybytes.accounts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerDto {
    @NotEmpty(message = "name cant be null")
    @Size(min = 5 , max = 30,message = "name must be betw 5 to 30 chars")
    private String name;
    @NotEmpty(message = "email cant be null")
    @Email(message = "email must be valid")
    private String email;
    @Pattern(regexp = "(^$|[0-9]{10})",message = "mob must be 10 digits")
    private String mobileNumber;

    private AccountsDto accountsDto;
}

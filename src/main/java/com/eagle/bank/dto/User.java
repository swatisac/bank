package com.eagle.bank.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class User {

    @NotBlank
    private String name;

    @NotBlank
    @Pattern(regexp = "^\\+[1-9]\\d{1,14}$")
    private String phoneNumber;

    @NotBlank
    @Email
    private String email;

    private Address address;

    @Data
    public static class Address {

        @NotBlank
        private String line1;

        private String line2;
        private String line3;

        @NotBlank
        private String town;

        @NotBlank
        private String county;

        @NotBlank
        private String postcode;
    }
}


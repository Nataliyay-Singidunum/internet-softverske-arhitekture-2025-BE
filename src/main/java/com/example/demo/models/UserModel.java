package com.example.demo.models;

import com.example.demo.validators.ContactNumberConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data  // pravi nam sam gettere i settere
@NoArgsConstructor
@AllArgsConstructor


public class UserModel {
    private int id;
    @NotBlank  //proverava da li su prazna sledeca polja
    private String firstName;
    @NotBlank
    private String lastName;
    @Email  // proverava da li je sledece polje string
    private String email;
    @ContactNumberConstraint  // proverava po nasem custom validatoru
    private String contactNumber;
}

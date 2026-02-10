package com.Console_Based.Banking_Application.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class AccountCreationModel {

    private String surname;
    private String name;
    private LocalDate  dateOfBirth;
    private int age;
    private String motherName;
    private String fatherName;
    private String Occupation;
    private BigInteger annualIncome;
    private BigInteger addarNo;
    private String panCardNo;
    private String houseNo;
    private String village;
    private String mandal;
    private String state;
    private String district;
    @Id
    private BigInteger accountNumber;
    private BigInteger number;
    private String password;
    private Double balance;
}
